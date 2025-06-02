# US 315 - Add video of simulation to the proposal

## 1. Context

The client has requested the addition of a feature that allows a simulation video to be linked to a show proposal.

## 2. Requirements

"**US315** As CRM Collaborator, I want to add a video of the simulated show so the customer can have a preview of the show."

- Implement the ability to attach a valid video link representing the simulation of the show to a proposal.

**Client Specifications:**

> **Question:** Para confirmar, será efetivamente um ficheiro de vídeo, ou é suficiente um link para um vídeo?
>
> > **Answer:** É um link...

**Acceptance Criteria:**

- **US315.1** The simulation video link can only be added to show proposals with the status "Open" or "Tested".
- **US315.2** The simulation video link can only be added once.

**Dependencies/References:**

- This user story depends on **US 210 - Authentication and authorization**, as the CRM collaborator must be authenticated and authorized  to add the video link.
- This user story depends on **US 310 - Create Show Proposal**, since a show proposal must exist in the system to add the video link to.

## 3. Analysis

The team decided to locate show proposals by first selecting the customer, which will narrow down the list of proposals.
It was also decided to only display the show proposals without a video link.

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

### 4.4. Acceptance Tests

**Test 1:** Verifies that a video can be added to `ShowProposal` if it has the `OPEN` status.

**Refers to Acceptance Criteria:** US315.1

````java
@Test
void addVideoShouldSetVideoWhenOpen() {
    ShowProposal proposal = createOpenProposal();
    proposal.addVideo(video);
    assertEquals(video.toString(), proposal.video());
}
````

**Test 2:** Verifies that a video can be added to `ShowProposal` if it has the `TESTED` status.

**Refers to Acceptance Criteria:** US315.1

````java
@Test
void addVideoShouldSetVideoWhenTested() {
    ShowProposal proposal = createOpenProposal();
    proposal.test();
    proposal.addVideo(video);
    assertEquals(video.toString(), proposal.video());
}
````

**Test 3:** Verifies that is not possible to add a video to a `ShowProposal` that are not in the `OPEN` or `TESTED` status.

**Refers to Acceptance Criteria:** US315.1

````java
@Test
void addVideoShouldThrowIfStatusNotOpenOrTested() {
    ShowProposal proposal = createOpenProposal();
    proposal.close();
    assertThrows(IllegalArgumentException.class, () -> proposal.addVideo(video));
}
````

**Test 4:** Checks a video can be added to a `ShowProposal` that already contains a video. 

**Refers to Acceptance Criteria:** US315.2

````java
@Test
void addVideoShouldThrowIfVideoAlreadyExists() {
    ShowProposal proposal = createOpenProposal();
    proposal.addVideo(video);
    assertThrows(IllegalArgumentException.class, () -> proposal.addVideo(video));
}
````

## 5. Implementation

**AddVideoController:**

````java
public class AddVideoController {
    private final AuthorizationService authz;
    private final CustomerManagementService customerSvc;
    private final ShowProposalManagementService showService;

    public AddVideoController() {
        ShowProposalRepository showRepository = PersistenceContext.repositories().showProposals();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();
        this.authz = AuthzRegistry.authorizationService();
        this.customerSvc = new CustomerManagementService(new CustomerBuilder(), customerRepository);
        this.showService = new ShowProposalManagementService(new ShowProposalBuilder(), showRepository);
    }

    public Iterable<Customer> getAllCustomers() {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);
        return customerSvc.allCustomers();
    }

    public Iterable<ShowProposal> getProposals(Customer customer) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);
        return showService.showProposalsWithoutVideo(customer);
    }

    public boolean addVideo(ShowProposal proposal, String video) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        try {
            showService.addVideo(proposal, video);
            return true;
        }catch (IllegalArgumentException e){
            return false;
        }
    }
}
````

**ShowProposalManagementService:**

````java
public class ShowProposalManagementService {
    private final ShowProposalRepository proposalRepository;
    private final ShowProposalBuilder proposalBuilder;
    
    public ShowProposalManagementService(ShowProposalBuilder proposalBuilder, ShowProposalRepository proposalRepository) {
        this.proposalBuilder = proposalBuilder;
        this.proposalRepository = proposalRepository;
    }
    
    public Iterable<ShowProposal> showProposalsWithoutVideo(Customer customer) {
        return proposalRepository.findWithoutVideoByCustomer(customer.identity().toString());
    }

    public ShowProposal addVideo(ShowProposal proposal, String video) {
        proposal.addVideo(ShowProposalVideo.valueOf(video));
        return this.proposalRepository.save(proposal);
    }
}
````

**CustomerManagementService:**

````java
public class CustomerManagementService {
    private final CustomerBuilder customerBuilder;
    private final CustomerRepository customerRepository;
    
    public CustomerManagementService(CustomerBuilder customerBuilder, CustomerRepository customerRepository) {
        this.customerBuilder = customerBuilder;
        this.customerRepository = customerRepository;
    }

    public Iterable<Customer> allCustomers() {
        return customerRepository.findAll();
    }
}
````

**ShowProposal:**

````java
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
    
    @Embedded
    private ShowProposalVideo video;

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
    
    public String video() {
        Preconditions.ensure(this.video != null, "Link to simulation video is not present");
        return this.video.toString();
    }

    public void addVideo(ShowProposalVideo video) {
        Preconditions.nonNull(video, "Link to simulation video cannot be null");
        Preconditions.ensure(this.video == null, "Link to simulation video already exists");
        Preconditions.ensure(status.isOpen() || status.isTested(), "Only open or tested proposal can add a video");
        this.video = video;
    }
    
    public boolean isForCustomer(String customerVAT) {
        Preconditions.nonEmpty(customerVAT, "VAT number cannot be null or empty");
        return this.showRequest.getCustomer().identity().toString().equals(customerVAT);
    }
    
    public boolean hasVideo() {
        return this.video != null;
    }
}
````

### Main Commits:

> **30/05/2025 00:56** feat: Implemented the domain layer for us315
> 
> Updated the show proposal to have a simulation video link.
> 
> - Created the simulation video link value object for the `ShowProposal` entity.
 
> **31/05/2025 18:07** feat: Implemented the application layer for us315
> 
> Developed the application logic for adding a video link to a show proposal.
> 
> - Added a controller to orchestrate the video association process.
> - Updated `ShowProposalManagementService` to add the necessary methods.
> - Updated the repository and persistence mechanism for `ShowProposal`.

> **31/05/2025 21:41** feat: Implemented the presentation layer for us315
>
> Built the presentation layer to support the addition of a video link to a `ShowProposal` entity.

## 6. Integration/Demonstration

![Demonstration-1.png](demonstration-1.png)
![Demonstration-2.png](demonstration-2.png)

## 7. Observations

None.