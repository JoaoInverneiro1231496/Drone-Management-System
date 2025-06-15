# US 318 - Templates for Show Proposals

## 1. Context

*This User Story should be developed and completed in Sprint 3.*

*The task aims to allow the CRM Manager to configure templates used to format show proposals. These templates are required to ensure that the proposals sent to customers follow a predefined and professional format.*

## 2. Requirements

**US318** - As CRM Manager, I want to be able to configure the template that formats the document to be sent to
the customer. The plugin used to validate the proposal template must be previously registered in the system.

To create a Proposal Template it's needed:

- Name
- Template file (.txt)

The template file must contain the personalized information enclosed in square brackets "[ ]".

The plugin (already registered in the system) will validate the template before accepting and registering it in the system.

**Acceptance Criteria:**

- US318.1 Only the CRM Manager can register a new template to be used for proposals.
- US318.2 The system validates the template using the associated plugin before accepting it.
- US318.3 The plugin used to validate de template needs to be already registered in the system.
- US318.4 Templates must be stored and listed in the system for future use.

**Dependencies/References:**

- This user story is used on **US 316 - Send Show Proposal to the Customer**, which uses the registered template to generate the proposal.
- This user story is used on **US 347 - Proposal Generation**, which relies on templates to produce the final document.

## 3. Analysis

*Templates allow consistent formatting of show proposals. These templates are validated using plugins to ensure they conform to the expected structure and syntax. Once validated and stored, they are selectable when generating proposals.*

### Relevant Domain Model Excerpts

**Show Proposal Aggregate**

![Domain Model Excerpt](domain%20model%20excerpt.svg)


## 4. Design

### 4.1. Realization

![Sequence Diagram](sequence%20diagram.svg)

### 4.2. Class Diagram

![a class diagram](class%20diagram.svg "A Class Diagram")

### 4.3. Applied Patterns

- Aggregate
- Entity
- Value Object
- Service
- MVC
- Layered Architecture

### 4.4. Acceptance Tests


**Test 1:** *Verifies that it is not possible to ...*

**Refers to Acceptance Criteria:** US101.1


```
@Test(expected = IllegalArgumentException.class)
public void ensureXxxxYyyy() {
	...
}
````

## 5. Implementation

**RegisterTemplateController**

````java
public class RegisterTemplateController {
    private final AuthorizationService authz;
    private final TemplateManagementService templateService;
    private final ShowProposalPluginService showProposalPluginService;

    public RegisterTemplateController() {
        TemplateRepository templateRepo = PersistenceContext.repositories().templates();
        ShowProposalPluginRepository pluginRepository = PersistenceContext.repositories().showProposalPlugins();

        authz = AuthzRegistry.authorizationService();
        templateService = new TemplateManagementService(templateRepo);
        showProposalPluginService = new ShowProposalPluginService(pluginRepository);
    }

    public Iterable<ShowProposalPlugin> getPlugins(){
        return showProposalPluginService.allplugins();
    }

    public boolean registerTemplate(String templateName, String fileName, ShowProposalPlugin plugin) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_MANAGER);

        return templateService.registerTemplate(templateName, fileName, plugin);

    }
}
````

**TemplateManagementService**

````java
public class TemplateManagementService {
    private final TemplateRepository templateRepository;

    public TemplateManagementService(TemplateRepository templateRepository) {
        this.templateRepository = templateRepository;
    }

    public boolean registerTemplate(String templateName, String fileName, ShowProposalPlugin plugin) {
        ShowProposalTemplate template = TemplateFactory.makeTemplate(templateName, fileName, plugin);

        PluginService pluginService = new PluginService("showProposal", plugin.pluginFile());

        try {
            boolean success = pluginService.runPlugin("templateFiles/" + fileName);
            if (success) {
                return (this.templateRepository.save(template) != null);
            }
            return false;
        } catch (Exception e) {
            return false;
        }

    }
    
    public Iterable<ShowProposalTemplate> allTemplates() {
        return this.templateRepository.findAll();
    }
}
````

**ShowProposalPluginService**

````java
public class ShowProposalPluginService implements RunPluginValidation {

    private final AuthorizationService authz;
    private final ShowProposalPluginRepository showProposalPluginRepository;
    private final TemplateRepository templateRepository;

    private final String pluginType = "showProposal";

    public ShowProposalPluginService(ShowProposalPluginRepository showProposalPluginRepository) {
        this.authz = AuthzRegistry.authorizationService();
        this.showProposalPluginRepository = showProposalPluginRepository;
        this.templateRepository = PersistenceContext.repositories().templates();
    }

    public ShowProposalPlugin registerPlugin(String pluginName, String fileName) {
        ShowProposalPlugin plugin = new ShowProposalPlugin(PluginName.valueOf(pluginName), PluginFileName.valueOf(fileName));
        return this.showProposalPluginRepository.save(plugin);
    }

    public Iterable<ShowProposalPlugin> allplugins() {
        return this.showProposalPluginRepository.findAll();
    }

    public String generateDocument(ShowProposal showProposal){
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_MANAGER);

        SystemUser author = authz.session().get().authenticatedUser();
        DocumentGenerator generator = new DocumentGenerator();
        return generator.generate(showProposal, author.name().toString());
    }

    public boolean runPlugin(String fileToBeTested, ShowProposal proposal) {
        ShowProposalPlugin plugin = getPluginByTemplateName(proposal.templateName());
        return runPluginValidation(fileToBeTested, plugin.pluginFile());
    }

    @Override
    public boolean runPluginValidation(String fileToBeTested, String pluginGrammar) {

        PluginService pluginService = new PluginService(pluginType, pluginGrammar);

        try {

            System.out.println("\nTesting if the generated Show Proposal Document is valid according to the plugin...\n");

            // Run parsers
            boolean success = pluginService.runPlugin(fileToBeTested);

            if(success) {
                System.out.println("The generated Show Proposal Document pass the plugin as expected!\n");
            } else {
                System.out.println("The generated Show Proposal Document didn't pass the plugin as expected!\n");
            }

            return success;

        } catch (Exception e) {
            return false;
        }

    }

    public ShowProposalPlugin getPluginByTemplateName(String templateName) {
        return this.templateRepository.findShowProposalPluginByTemplateName(templateName);
    }
}
````

**ShowProposalTemplate**

````java
public class ShowProposalTemplate implements AggregateRoot<Long> {

    private Long id;

    private TemplateName name;

    private TemplateFormat format;

    private ShowProposalPlugin plugin;
    
    private Long version;

    public ShowProposalTemplate(TemplateName name, TemplateFormat format, ShowProposalPlugin plugin) {
        Preconditions.noneNull(name, format, plugin);
        this.name = name;
        this.format = format;
        this.plugin = plugin;
    }

    protected ShowProposalTemplate() {
        // for ORM only
    }

    public TemplateName name() {
        return this.name;
    }

    public TemplateFormat format() {return this.format;}

    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof ShowProposalTemplate)) return false;
        return this.name.equals(((ShowProposalTemplate) other).name);
    }

    @Override
    public Long identity() {
        return this.id;
    }

    //Created to be called only in InMemoryTemplateRepository
    public ShowProposalPlugin plugin() { return this.plugin; }
}
````

## 6. Integration/Demonstration

*In this section the team should describe the efforts realized in order to integrate this functionality with the other parts/components of the system*

*It is also important to explain any scripts or instructions required to execute an demonstrate this functionality*

## 7. Observations

*This section should be used to include any content that does not fit any of the previous sections.*

*The team should present here, for instance, a critical prespective on the developed work including the analysis of alternative solutioons or related works*

*The team should include in this section statements/references regarding third party works that were used in the development this work.*