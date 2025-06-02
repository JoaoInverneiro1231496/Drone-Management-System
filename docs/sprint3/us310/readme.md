# US 310 - Create Show Proposal

## 1. Context

The client has requested the development of a feature that enables the initiation of the show proposal creation process.

## 2. Requirements

"**US310** As a CRM Collaborator I want to start the process for creating a show proposal so that we can reply to the customer."

- Implement functionality that allows CRM collaborators to begin the process of creating a show proposal.
- The proposal must specify the total number of drones intended for the show. Currently, every figure in the show must utilize all available drones.
- The show proposal must follow a predefined template.

**Client Specifications:**

> **Question:**  Sempre que o CRM collaborator cria uma proposta é obrigado a escolher um template antes?
>
> > **Answer:** Acho que está claro que uma proposta é baseada numa template. Criar uma proposta sem escolher a template não faz sentido.

> **Question:** Bom dia, como é que os show proposals são identificados no sistema, ou seja, quando se pesquisa por um show proposal por exemplo, pesquisa-se pelo quê?
>
> > **Answer:** Pode-se pesquisar por muita coisa. Por exemplo, cliente, CRM Controller, figuras incluídas na proposta, data, número de drones, modelos de drones, etc.

**Acceptance Criteria:**

- **US310.1** The creation of a show proposal must be initiated from an existing show request.
- **US310.2** Each show proposal must be linked to a specific template.
- **US310.3** A newly created proposal must be assigned the status "Open" by default.

**Dependencies/References:**

- This user story depends on **US 210 - Authentication and authorization**, as the CRM collaborator must be authenticated and authorized to access the show proposal creation.
- This user story depends on **US 230 - Show Request**, since a show proposal must originate from an existing show request.
- Show proposal templates must exist in the system so that the show proposal can be associated with.

## 3. Analysis

The team agreed to prompt the user with data from the linked show request, allowing the user to modify any relevant fields as needed.

The team also decided that the search for show requests should follow **US235** implementation.

### Relevant Domain Model Excerpt

![Domain Model Excerpt](domain%20model%20excerpt.svg)

### System Sequence Diagram

![System Sequence Diagram](system%20sequence%20diagram.svg)

## 4. Design

### 4.1. Realization

![Sequence Diagram](sequence%20diagram.svg)

### 4.2. Class Diagram

![Class Diagram](class%20diagram.svg)

### 4.3. Applied Patterns

- Aggregate
- Entity
- Value Object
- Service
- MVC
- Layered Architecture
- Builder

### 4.4. Acceptance Tests

**Test 1:** Verifies that it is not possible to create a `ShowProposal` without a `ShowRequest`.

**Refers to Acceptance Criteria:** US310.1

````java
@Test
void creatingProposalWithoutRequestShouldThrowException() {
    assertThrows(IllegalArgumentException.class, () ->
            new ShowProposal(null, place, duration, date, droneQtd, template)
    );
}
````

**Test 2 to 9:** Ensures that the `ShowProposal` contains the provided data.

````java
private ShowProposal createOpenProposal() {
    return new ShowProposal(request, place, duration, date, droneQtd, template);
}

@Test
void proposalShouldContainProvidedAddress() {
    ShowProposal proposal = createOpenProposal();
    assertEquals(place.getAddress().toString(), proposal.address());
}

@Test
void proposalShouldContainProvidedHeight() {
    ShowProposal proposal = createOpenProposal();
    assertEquals(place.getHeight(), proposal.height());
}

@Test
void proposalShouldContainProvidedDuration() {
    ShowProposal proposal = createOpenProposal();
    assertEquals(duration.value(), proposal.duration());
}

@Test
void proposalShouldContainProvidedDate() {
    ShowProposal proposal = createOpenProposal();
    assertEquals(date.dateToString(), proposal.date());
}

@Test
void proposalShouldContainProvidedTime() {
    ShowProposal proposal = createOpenProposal();
    assertEquals(date.timeToString(), proposal.time());
}

@Test
void proposalShouldContainProvidedDroneQuantity() {
    ShowProposal proposal = createOpenProposal();
    assertEquals(droneQtd.value(), proposal.droneQtd());
}

@Test
void proposalShouldContainProvidedTemplateName() {
    ShowProposal proposal = createOpenProposal();
    assertEquals(template.name().toString(), proposal.templateName());
}

@Test
void proposalShouldContainProvidedTemplateFile() {
    ShowProposal proposal = createOpenProposal();
    assertEquals(template.format().toString(), proposal.templateFileName());
}
````

**Test 10:** Verifies that it is not possible to create a `ShowProposal` without a `ShowProposalTemplate`.

**Refers to Acceptance Criteria:** US310.2

````java
@Test
void creatingProposalWithoutTemplateShouldThrowException() {
    assertThrows(IllegalArgumentException.class, () ->
            new ShowProposal(request, place, duration, date, droneQtd, null)
    );
}
````

**Test 11:** Validates that a `ShowProposal` is created with the `OPEN` status by default.

**Refers to Acceptance Criteria:** US310.3

````java
@Test
void proposalStatusShouldBeOpenOnCreation() {
    ShowProposal proposal = createOpenProposal();
    assertEquals(ShowProposalStatus.OPEN.toString(), proposal.status());
}
````

**Test 12:** Checks that a `ShowProposal` built with `ShowProposalBuilder` cannot be created without a `ShowRequest`.

**Refers to Acceptance Criteria:** US310.1

````java
@Test
void withRequestObjectNullShouldThrow() {
    ShowProposalBuilder builder = new ShowProposalBuilder();
    assertThrows(IllegalArgumentException.class, () -> builder.withShowRequest((ShowRequest) null));
}
````

**Test 13:** Checks that a `ShowProposal` built with `ShowProposalBuilder` cannot be created without a `ShowProposalTemplate`.

**Refers to Acceptance Criteria:** US310.2

````java
@Test
void withTemplateObjectNullShouldThrow() {
    ShowProposalBuilder builder = new ShowProposalBuilder();
    assertThrows(IllegalArgumentException.class, () -> builder.withTemplate((ShowProposalTemplate) null));
}
````

## 5. Implementation

**RegisterProposalController:**

```java
public class RegisterProposalController {
    private final AuthorizationService authz;
    private final ShowProposalManagementService showService;
    private final TemplateManagementService templateService;

    public RegisterProposalController() {
        this.authz = AuthzRegistry.authorizationService();
        ShowProposalRepository showRepository = PersistenceContext.repositories().showProposals();
        TemplateRepository templateRepository = PersistenceContext.repositories().templates();
        this.showService = new ShowProposalManagementService(new ShowProposalBuilder(), showRepository);
        this.templateService = new TemplateManagementService(templateRepository);
    }
    
    public Iterable<ShowProposalTemplate> templates() {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);
        return this.templateService.allTemplates();
    }
    
    public boolean registerProposal(ShowRequest showRequest, String address, int height, int duration,
                                    String date, String time, int droneQtd, ShowProposalTemplate template) {

        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        try {
            // Register the show proposal
            showService.registerProposal(showRequest, address, height, duration, date, time, droneQtd, template);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

}
```

**ShowProposalManagementService:**

```java
public class ShowProposalManagementService {
    private final ShowProposalRepository proposalRepository;
    private final ShowProposalBuilder proposalBuilder;
    
    public ShowProposalManagementService(ShowProposalBuilder proposalBuilder, ShowProposalRepository proposalRepository) {
        this.proposalBuilder = proposalBuilder;
        this.proposalRepository = proposalRepository;
    }
    
    public ShowProposal registerProposal(ShowRequest showRequest, String address, int height, int duration,
                                         String date, String time, int droneQtd, ShowProposalTemplate template) {

        this.proposalBuilder.withShowRequest(showRequest).withPlace(address, height).withDuration(duration)
                .withDate(date, time).withDroneQtd(droneQtd).withTemplate(template);
        ShowProposal proposal = this.proposalBuilder.build();
        return this.proposalRepository.save(proposal);
    }
}
```

**TemplateManagementService:**

```java
public class TemplateManagementService {
    private final TemplateRepository templateRepository;
    
    public TemplateManagementService(TemplateRepository templateRepository) {
        this.templateRepository = templateRepository;
    }

    public Iterable<ShowProposalTemplate> allTemplates() {
        return this.templateRepository.findAll();
    }
}
```

**ShowProposalBuilder:**

```java
public class ShowProposalBuilder implements DomainFactory<ShowProposal> {
    private ShowPlace place;
    private ShowDuration duration;
    private ShowDate date;
    private ShowDroneQtd droneQtd;
    private ShowProposalTemplate template;
    private ShowRequest showRequest;

    public ShowProposalBuilder withPlace(String address, int height) {
        return this.withPlace(Address.valueOf(address), height);
    }

    public ShowProposalBuilder withDuration(int minutes) {
        this.duration = ShowDuration.valueOf(minutes);
        return this;
    }

    public ShowProposalBuilder withDate(String date, String time) {
        this.date = ShowDate.valueOf(date, time);
        return this;
    }
    
    public ShowProposalBuilder withDroneQtd(int droneQtd) {
        this.droneQtd = ShowDroneQtd.valueOf(droneQtd);
        return this;
    }

    public ShowProposalBuilder withTemplate(ShowProposalTemplate template) {
        Preconditions.nonNull(template);
        this.template = template;
        return this;
    }
    
    public ShowProposalBuilder withShowRequest(ShowRequest showRequest) {
        Preconditions.nonNull(showRequest);
        this.showRequest = showRequest;
        return this;
    }
    
    @Override
    public ShowProposal build() {
        return new ShowProposal(this.showRequest, this.place, this.duration, this.date, this.droneQtd, this.template);
    }
}
```

**ShowProposal:**

```java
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
    
    @Version
    private Long version;

    public ShowProposal(ShowRequest request, ShowPlace place, ShowDuration duration,
                        ShowDate date, ShowDroneQtd quantity, ShowProposalTemplate template) {
        Preconditions.noneNull(request, place, duration, date, quantity, template);
        this.showRequest = request;
        this.place = place;
        this.duration = duration;
        this.date = date;
        this.droneQtd = quantity;
        this.template = template;

        this.status = ShowProposalStatus.OPEN;
    }
    
    protected ShowProposal() {
        // for ORM only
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

### Main Commits:

> **25/05/2025 16:39** feat: Implemented the domain layer for us310
> 
> Defined the core domain entities related to the show proposal.
> 
> - Created the status value object for the `ShowProposal` entity.
> - Added the `ShowProposal` entity to the domain layer.
> - Created `ShowProposalBuilder` to handle `ShowProposal` instantiation.

> **25/05/2025 17:26** feat: Implemented the application layer for us310
> 
> Developed the application logic for registering a show proposal in the system.
> 
> - Added a controller to orchestrate the registration process.
> - Introduced `ShowProposalManagementService` to manage `ShowProposal` entities.
> - Implemented a repository and persistence mechanism for `ShowProposal`.

> **26/05/2025 14:51** feat: Implemented the presentation layer for us310
>
> Built the presentation layer to support show proposal registration in the system.


## 6. Integration/Demonstration

![Demonstration-1.png](demonstration-1.png)
![Demonstration-2.png](demonstration-2.png)
![Demonstration-3.png](demonstration-3.png)

## 7. Observations

None.