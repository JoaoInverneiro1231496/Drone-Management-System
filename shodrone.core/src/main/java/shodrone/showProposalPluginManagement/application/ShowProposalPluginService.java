package shodrone.showProposalPluginManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.common.domain.PluginFileName;
import shodrone.common.domain.PluginName;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.pluginManagement.application.PluginService;
import shodrone.pluginManagement.application.RunPluginValidation;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalPluginManagement.domain.ShowProposalPlugin;
import shodrone.showProposalPluginManagement.repositories.ShowProposalPluginRepository;
import shodrone.templateManagement.repositories.TemplateRepository;
import shodrone.userManagement.domain.ShodroneRoles;

public class ShowProposalPluginService implements RunPluginValidation {

    private final AuthorizationService authz;
    private final ShowProposalPluginRepository showProposalPluginRepository;
    private final TemplateRepository templateRepository;

    private final String pluginType = "showProposal";

    /**
     * Constructs the service with the given repository.
     *
     * @param showProposalPluginRepository the repository used for persistence operations
     */
    public ShowProposalPluginService(ShowProposalPluginRepository showProposalPluginRepository) {
        this.authz = AuthzRegistry.authorizationService();
        this.showProposalPluginRepository = showProposalPluginRepository;
        this.templateRepository = PersistenceContext.repositories().templates();
    }

    /**
     * Registers a new show proposal template with the given name and file name.
     *
     * @param pluginName the name of the plugin (must be valid and non-empty)
     * @param fileName     the name of the file (must be a valid .g4 file name)
     * @return the newly registered {@link ShowProposalPluginService}
     * @throws IllegalArgumentException if validation fails within the factory
     */
    public ShowProposalPlugin registerPlugin(String pluginName, String fileName) {
        ShowProposalPlugin plugin = new ShowProposalPlugin(PluginName.valueOf(pluginName), PluginFileName.valueOf(fileName));
        return this.showProposalPluginRepository.save(plugin);
    }

    /**
     * Retrieves all existing show proposal templates.
     *
     * @return an {@link Iterable} collection of {@link ShowProposalPluginService} instances
     */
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
