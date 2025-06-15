# US 312 - Add Figure to a Proposal

## 1. Context

The objective of this User Story is to enable the addition of an available Figure to a Show Proposal.

This user story will be fully documented and implemented within the duration of the 3rd Sprint of the Integrative Project.


## 2. Requirements

> **US 312** - As a CRM Collaborator, I want to add one of the available figures to a show proposal.

### Specifications:

> * Any active figure can be added to the show proposal.
>
>
> * A figure may have more than one occurrence in a show, but never in two consecutive positions.
>
>
> * For each figure, it must be established the relation between each drone type in the figure and the drone models in the show.

**Client Specifications:**

> **Question:**  
> Temos uma dúvida em relação ao requisito sobre a adição de figuras ao show proposal (US312).
> Gostaríamos de confirmar se alguma das opções seguintes se enquadra nos objetivos deste requisito:
>
> * Cada figura precisa obrigatoriamente utilizar todos os drone models definidos no show proposal (ou seja, cada drone type da figura poderia estar associado a mais de um drone model)?
> 
> 
> * O conjunto completo das figuras no show proposal é que, no final, devem cobrir todos os drone models?
> 
> 
> * Ou então isto nem sequer se aplica no contexto do show...
> 
> > **Answer:**  
> Os requisitos são claros: qualquer figura do show usa TODOS os drones desse mesmo show. Não podem ficar drones de fora.  
> Quanto à relação entre tipo de drone numa figura e o modelo de drone, não parece sensato que um tipo de drone numa figura possa ser implementado por mais do que um modelo de drone. Era uma confusão...


>Agradecemos desde já pela atenção!

**Acceptance Criteria:**

- US312.1 - The system should permit the CRM Collaborator to only add any active figure to a show proposal.
- US312.2 - The system must ensure that the selected figure is compatible with the selected show proposal.
- US312.2 - The system must ensure that a selected figure with multiple occurrences is not in a consecutive position.

**Dependencies/References:**

- This user story depends on **US 210 - Authentication and authorization**, as the CRM collaborator must be authenticated and authorized to add figures to show proposals.
- This user story depends on **US 220 - Register Customer**, as there needs to exist a customer in the system so that a customer exclusive catalogue can be obtained. 
- This user story depends on **US 233 - Add Figure to the Catalogue**, as there needs to exist a Figure in the system in order to add figures to a proposal.
- This user story depends on **US 310 - Create a Show Proposal**, as there needs to exist a Show Proposal in the system in order to add figures to it.
- This user story depends on **US 311 - Add drones to a Proposal**, as there needs to exist at least one Drone Model in the chosen proposal to add a figure.
- This user story depends on **US 340 - DSL Plugin**, as there needs to exist a DSL Plugin in the system for it to extract drone types from the figure. 

## 3. Analysis

*To support this new functionality described in the User Story, the team analysed how the drones are supposed to work in a show and how they could be selected to be in a proposal. Based on the current domain model we can present the most important parts and the general functionality of the system.*

### Relevant Domain Model Excerpts

**Figure Aggregate**

![Domain Model Excerpt 1](domain%20model%20excerpt1.svg)

**Show Proposal Aggregate**

![Domain Model Excerpt 2](domain%20model%20excerpt2.svg)

### System Sequence Diagram

![System Sequence Diagram](system%20sequence%20diagram.svg)


## 4. Design

*This section outlines the realization of the functionality, including the sequence diagram, the class diagram, design patterns used and the main tests designed to validate the implementation.*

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
- Factory
- Layered Architecture

### 4.4. Acceptance Tests

Include here the main tests used to validate the functionality. Focus on how they relate to the acceptance criteria. May be automated or manual tests.

**Tests 1 to 2:** *Verifies that it is only possible to add an active `Figure`*

**Refers to Acceptance Criteria:** US312.1


```java
@Test
void constructorShouldCreateValidFigureEntry() {
    FigureEntry figureEntry = new FigureEntry(testFigure, testPosition, testDroneTypeModels);

    assertNotNull(figureEntry);
    assertEquals(testFigure.name().toString(), figureEntry.figure());
    assertEquals(testPosition.position(), figureEntry.figurePosition());
    assertEquals(testDroneTypeModels, figureEntry.droneTypeModels());
}
````

## 5. Implementation

**AddFigureToProposalController**

```java
package shodrone.showProposalManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.dslPluginManagement.application.DslPluginService;
import shodrone.figureManagement.application.FigureManagerService;
import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.userManagement.domain.ShodroneRoles;

import java.util.List;
import java.util.Map;

public class AddFigureToProposalController {

    private final AuthorizationService authz;
    private final ShowProposalManagementService showProposalSvc;
    private final FigureManagerService figureSvc;
    private final DslPluginService dslPluginSvc;
    
    public AddFigureToProposalController() {
        ShowProposalRepository showRepository = PersistenceContext.repositories().showProposals();
        FigureRepository figureRepository = PersistenceContext.repositories().figures();

        this.authz = AuthzRegistry.authorizationService();
        this.showProposalSvc = new ShowProposalManagementService(null, showRepository);
        this.figureSvc = new FigureManagerService(null, figureRepository, null);
        this.dslPluginSvc = new DslPluginService();
    }
    
    public Iterable<ShowProposal> getAllProposals() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return showProposalSvc.allProposals();
    }

    public List<String> getFigureDroneTypes(Figure figure) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);
        return dslPluginSvc.extractDroneTypes(figure);
    }

    public boolean validateFigureCompatibility(ShowProposal proposal, List<String> droneTypes) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return showProposalSvc.validateFigureCompatibility(proposal, droneTypes);
    }

    public List<Figure> getExclusiveCatalogue(ShowProposal proposal) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return figureSvc.exclusiveCatalogue(proposal);
    }

    public boolean addFigureToProposal(ShowProposal proposal, Figure figure, Map<String, List<String>> modelTypeMap) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        try {
            showProposalSvc.addFigureToProposal(proposal, figure, modelTypeMap, getFigureDroneTypes(figure));
            return true;
        } catch(IllegalArgumentException e) {
            System.out.println("Error adding figure to proposal: " + e.getMessage());
            return false;
        }
    }
}
```

**ShowProposalManagementService**

```java
package shodrone.showProposalManagement.application;

import shodrone.customerManagement.domain.Customer;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.figureManagement.domain.Figure;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showProposalManagement.domain.DroneModelEntry;
import shodrone.showProposalManagement.domain.*;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.showProposalPluginManagement.application.ShowProposalPluginService;
import shodrone.showProposalPluginManagement.domain.ShowProposalPlugin;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.templateManagement.domain.ShowProposalTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ShowProposalManagementService {
    private final ShowProposalRepository proposalRepository;
    private final ShowProposalBuilder proposalBuilder;

    public ShowProposalManagementService(ShowProposalBuilder proposalBuilder, ShowProposalRepository proposalRepository) {
        this.proposalBuilder = proposalBuilder;
        this.proposalRepository = proposalRepository;
    }

    public Iterable<ShowProposal> allProposals() {
        return proposalRepository.findAll();
    }
    
    public ShowProposal addFigureToProposal(ShowProposal proposal, Figure figure, Map<String, List<String>> modelTypeMap, List<String> droneTypes) {
            List<DroneTypeModel> droneTypeModels = getDroneTypeModels(proposal, modelTypeMap);
            FigureEntry entry = FigureEntryFactory.makeFigureEntry(figure, proposal.lastFigurePosition() + 1, droneTypeModels);

            if(validateFigureCompatibility(proposal, droneTypes)) {
                proposal.addFigureEntry(entry);
                proposal = this.proposalRepository.save(proposal);
            } else throw new IllegalArgumentException("The figure is incompatible with the proposal's drone model inventory.");

        return proposal;
    }

    public boolean validateFigureCompatibility(ShowProposal proposal, List<String> droneTypes) {
        return droneTypes.size() >= proposal.models().size();
    }

    public List<DroneTypeModel> getDroneTypeModels(ShowProposal proposal, Map<String, List<String>> modelTypeMap) {
        List<DroneTypeModel> droneTypeModels = new ArrayList<>();
        modelTypeMap.forEach((k, vList) -> {
            vList.forEach(v -> {
                DroneTypeModel droneTypeModel = DroneTypeModelFactory.makeDroneTypeModel(proposal.getDroneModelEntry(k), v);
                droneTypeModels.add(droneTypeModel);
            });
        });
        return droneTypeModels;
    }
    }
```

**FigureManagerService**

```java
package shodrone.figureManagement.application;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import shodrone.categoryManagement.domain.Category;
import shodrone.customerManagement.domain.Customer;
import shodrone.dslManagement.domain.DSLVersion;
import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.domain.FigureBuilder;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.userManagement.domain.ShodroneUser;
import shodrone.userManagement.repositories.ShodroneUserRepository;

import java.util.List;
import java.util.Set;

@Component
public class FigureManagerService {

    private final FigureBuilder figureBuilder;
    private final FigureRepository figureRepository;
    private final ShodroneUserRepository shodroneUserRepository;
    @Autowired
    public FigureManagerService(final FigureBuilder figureBuilder, final FigureRepository figureRepository, final ShodroneUserRepository shodroneUserRepository) {
        this.figureBuilder = figureBuilder;
        this.figureRepository = figureRepository;
        this.shodroneUserRepository = shodroneUserRepository;
    }

    public List<Figure> exclusiveCatalogue(ShowProposal proposal) {
        return figureRepository.exclusiveCatalogue(proposal.showRequest().getCustomer());
    }
}
```
**DslPluginService**

```java
package shodrone.dslPluginManagement.application;

import org.antlr.v4.runtime.*;
import org.apache.commons.io.FilenameUtils;
import shodrone.figureManagement.domain.Figure;
import shodrone.pluginManagement.application.PluginService;
import shodrone.pluginManagement.application.RunPluginValidation;

import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;

public class DslPluginService implements RunPluginValidation {

    private final String pluginType = "dsl";

    public DslPluginService() {

    }

    public List<String> extractDroneTypes(Figure figure) {
        String fileToBeUsed = figure.dsl().toString();
        String grammar = FilenameUtils.getBaseName(figure.dslVersion().pluginFile());
        Path outputDirPath = Path.of("shodrone.core/src/main/java/shodrone/pluginManagement/domain", pluginType + "Plugin");
        Path fileToBeUsedPath = Path.of("shodrone.core/src/main/resources/txtFiles", pluginType + "Files");;

        try {
            // Load the file to be used
            Path inputPath = Paths.get(fileToBeUsedPath.toString(), fileToBeUsed);
            CharStream input = CharStreams.fromPath(inputPath);

            // Load the lexer and parser
            URL[] urls = {outputDirPath.toUri().toURL()};
            URLClassLoader classLoader = new URLClassLoader(urls);

            String packagePath = "shodrone.pluginManagement.domain." + pluginType + "Plugin.";
            String lexerClassName = packagePath + grammar + "Lexer";
            String parserClassName = packagePath + grammar + "Parser";

            Class<?> lexerClass = classLoader.loadClass(lexerClassName);
            Lexer lexer = (Lexer) lexerClass.getConstructor(CharStream.class).newInstance(input);

            CommonTokenStream tokens = new CommonTokenStream(lexer);

            Class<?> parserClass = classLoader.loadClass(parserClassName);
            Parser parser = (Parser) parserClass.getConstructor(TokenStream.class).newInstance(tokens);

            // Get the parse tree
            Method startRule = parserClass.getMethod("start");
            ParserRuleContext tree = (ParserRuleContext) startRule.invoke(parser);

            // Create and run the visitor
            DSLDroneTypeVisitor visitor = new DSLDroneTypeVisitor();
            visitor.visit(tree);

            return visitor.getDroneTypes();

        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}
```

**DroneTypeModelFactory**

```java
package shodrone.showProposalManagement.domain;

import java.util.List;
import java.util.Map;

public class DroneTypeModelFactory {

    public static DroneTypeModel makeDroneTypeModel(DroneModelEntry model, String type) {
        DroneType droneType = DroneType.valueOf(type);
        return new DroneTypeModel(model, droneType);
    }
}
```

**DroneTypeModel**

```java
package shodrone.showProposalManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;

@Entity
@Table(
        name = "T_DRONE_TYPE_MODEL"
)
public class DroneTypeModel implements AggregateRoot<Long> {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "drone_model_entry_id")
    private DroneModelEntry modelEntry;

    @Embedded
    private DroneType droneType;

    public DroneTypeModel(DroneModelEntry modelEntry, DroneType droneType) {
        Preconditions.nonNull(modelEntry);
        Preconditions.nonNull(droneType);
        this.modelEntry = modelEntry;
        this.droneType = droneType;
    }

    protected DroneTypeModel() {}

    public String droneModel() {
        return this.modelEntry.droneModel();
    }

    public String droneType() {
        return this.droneType.toString();
    }

    @Override
    public String toString() {
        return "Drone Model: " + droneModel() + ", " + droneType();
    }

    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    @Override
    public Long identity() {
        return this.id;
    }
}
```

**FigureEntryFactory**

```java
package shodrone.showProposalManagement.domain;

import shodrone.figureManagement.domain.Figure;
import shodrone.userManagement.domain.ShodroneUser;

import java.util.List;

public class FigureEntryFactory {

    public static FigureEntry makeFigureEntry(Figure figure, int position, List<DroneTypeModel> droneTypeModels) {
        FigurePosition figurePosition = FigurePosition.valueOf(position);
        return new FigureEntry(figure, figurePosition, droneTypeModels);
    }
}

```

**FigureEntry**

```java
package shodrone.showProposalManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.figureManagement.domain.Figure;

import java.util.List;

@Entity
@Table(
        name = "T_FIGURE_ENTRY"
)
public class FigureEntry implements AggregateRoot<Long> {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "figure_id")
    private Figure figure;

    @Embedded
    private FigurePosition figurePosition;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "figure_entry_id", nullable = false)
    private List<DroneTypeModel> models;

    public FigureEntry(Figure figure, FigurePosition figurePosition, List<DroneTypeModel> models) {
        Preconditions.nonNull(figure);
        Preconditions.nonNull(figurePosition);
        Preconditions.nonNull(models);
        Preconditions.nonEmpty(models);
        this.figure = figure;
        this.figurePosition = figurePosition;
        this.models = models;
    }

    protected FigureEntry() {}

    public String figure() {
        return this.figure.name().toString();
    }

    public int figurePosition() {
        return this.figurePosition.position();
    }

    @Override
    public String toString() {
        return "FigureEntry: " + figure() + ", " + figurePosition();
    }

    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    @Override
    public Long identity() {
        return this.id;
    }
}
```

**ShowProposal**

```java
package shodrone.showProposalManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import org.springframework.data.util.Pair;
import shodrone.common.domain.ShowDroneQtd;
import shodrone.common.domain.ShowDuration;
import shodrone.common.domain.ShowPlace;
import shodrone.showRequestManagement.domain.ShowDate;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.templateManagement.domain.ShowProposalTemplate;

import java.util.*;

@Entity
@Table(
        name = "T_SHOWPROPOSAL"
)
public class ShowProposal implements AggregateRoot<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    private ShowPlace place;

    @Embedded
    private Coordinates coordinates;

    @Embedded
    private ShowDuration duration;

    @Embedded
    private ShowDate date;

    @Embedded
    private ShowDroneQtd droneQtd;

    @Enumerated(EnumType.STRING)
    private ShowProposalStatus status;

    @ManyToOne
    @JoinColumn(name = "template_id", nullable = false)
    private ShowProposalTemplate template;

    @ManyToOne
    @JoinColumn(name = "request_id", nullable = false)
    private ShowRequest showRequest;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "show_proposal_id", nullable = false)
    private Set<FigureEntry> figureEntries = new HashSet<>();;

    @Embedded
    private ShowProposalVideo video;


    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "model_entry_id")
    private List<DroneModelEntry> modelEntries = new ArrayList<>();


    @Embedded
    private ShowProposalDocument document;

    @Version
    private Long version;

    public ShowProposal(ShowRequest request, ShowPlace place, Coordinates coordinates, ShowDuration duration,
                        ShowDate date, ShowDroneQtd quantity, ShowProposalTemplate template) {
        Preconditions.noneNull(request, place, coordinates, duration, date, quantity, template);
        this.showRequest = request;
        this.place = place;
        this.coordinates = coordinates;
        this.duration = duration;
        this.date = date;
        this.droneQtd = quantity;
        this.template = template;
        this.status = ShowProposalStatus.OPEN;
    }
    
    protected ShowProposal() {
        // for ORM only
    }
    
    public List<String> modelsWithoutQuantities() {
        Preconditions.nonEmpty(this.modelEntries, "There are no Drone Models associated with the Show Proposal");

        List<String> list = new ArrayList<>();
        for(DroneModelEntry entry : this.modelEntries) {
            list.add(entry.droneModel());
        }
        return list;
    }

    public boolean checkIdenticalAdjacent(FigureEntry entry) {
        return figureEntries.stream()
                .anyMatch(adjEntry -> adjEntry.figure().equals(entry.figure()) &&
                        adjEntry.figurePosition() == entry.figurePosition() - 1);
    }

    public void addFigureEntry(FigureEntry entry) {
        Preconditions.nonNull(entry, "Figure entry cannot be null");
        if(!this.figureEntries.isEmpty()) {
            Preconditions.ensure(!checkIdenticalAdjacent(entry), "The same figure cannot be added consecutively");
        }
        this.figureEntries.add(entry);
    }

    public int lastFigurePosition() {
        return this.figureEntries.size() - 1;
    }
}

```

### Main Commits:

> **12/06/2025 16:59** feat: Implemented/Updated domain classes for us312. #236 #240
>
> Developed the core domain entities related to the show proposal figure addition.
>
> - Created the `DroneType` value object for the `DroneTypeModel` entity.
> - Added/Updated the `DroneTypeModel` and `FigureEntry` entities to the domain layer.
> - Created/Updated `DroneTypeModelFactory` and `FigureEntryFactory` to handle `DroneTypeModel` and `FigureEntry` instantiation.

> **04/06/2025 17:15** feat: Implemented the AddFigureToProposalController for the application layer of us312 #236 #239
> 
> Developed the application logic for adding a figure to a show proposal.
> 
> - Added a controller to orchestrate the registration process.
> 
> **04/06/2025 17:18** feat: implemented/updated classes in the application layer for us312. #236 #239
>
> Developed the application logic for adding a figure to a show proposal.
>
> - Updated `ShowProposalManagementService` to manage the figure addition for `ShowProposal` entities.
> - Updated `FigureManagerService` to manage the exclusive catalogue of figures for a specific customer.

> **04/06/2025 17:20** feat: implemented/updated classes in the presentation layer for us312. #236 #240
>
> Built the presentation layer to support addition of figure to a show proposal.

## 6. Integration/Demonstration

![Demonstration-1.png](demonstration-1.png)
![Demonstration-2.png](demonstration-2.png)

## 7. Observations

No observations.