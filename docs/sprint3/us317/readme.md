# US 317 - Mark show proposal as accepted

## 1. Context

*This task introduces a new functionality that allows the CRM Collaborator to
mark a show proposal as accepted after it has been previously accepted by the
customer representative. This ensures synchronization between the customer and
Backoffice applications.*

## 2. Requirements

**US 317** As CRM Collaborator, I want to mark the proposal as accepted by the customer after it has been accepted
by a Customer Representative in the Customer App.

> **Question:** A funcionalidade será implementada de forma que o CRM Collaborator possa consultar, para um determinado cliente, se existe algum show proposal que já tenha sido aceite por um dos seus representativos (via Customer App). Caso exista, o Collaborator poderá então decidir marcar (ou não) essa proposta como formalmente aceite no sistema.
Esta abordagem está de acordo com o pretendido para esta user story?
>
> > **Answer:** É "representante", não "representativo".
O cenário que descreve não me parece mal.

> **Question:** Durante a análise e levantamento de requisitos, o nosso grupo identificou que existe menção de um estado intermédio entre a proposta ser concretizada pelo CRM Colaborator e o parecer positivo do Representante do Cliente.
Assim, em primeiro lugar, esse estado identificado existe? Na eventualidade da sua existência, qual seria o nome mais apropriado para esse estado (e.x Enviado, Parcialmente Aprovado, Implementado, etc.) ?
>
> > **Answer:** Lamento, mas não percebi. Talvez pudesse enumerar os estados.


**Acceptance Criteria:**

- US317.1. The system should validate that only proposals in a **SENT** state can be marked as accepted.

- US317.2. The system should allow the CRM Collaborator to mark a proposal as **ACCEPTED**

**Dependencies/References:**

- This user story depends on **US310 - Create Show Proposal**, as the show proposal needs to be registered in the system in order for it to be able to be marked as accepted.
- This user story depends on **US 316 - Send show proposal to the customer**, as the show proposal needs to be sent to the customer in order to be accepted.

## 3. Analysis

*To support this new functionality described in the User Story, the team conducted an analysis of the existing
domain and application logic related to show proposals and their lifecycle.*

### Relevant Domain Model Excerpts

**Show Proposal Aggregate**

![Domain Model Excerpt](domain%20model%20excerpt.svg)

## 4. Design


### 4.1. Realization

![Sequence Diagram](sequence%20diagram.svg)

### 4.2. Class Diagram

![Class diagram](class%20diagram.svg)

### 4.3. Applied Patterns

### 4.4. Acceptance Tests


**Test 1:** *Verifies that it is not possible to accept a proposal if it's not already been sent*

**Refers to Acceptance Criteria:** US317.1.


```java
@Test
void acceptShouldThrowIfNotSent() {
    ShowProposal proposal = createOpenProposal();
    assertThrows(IllegalStateException.class, proposal::accept);
}
````

**Test 2:** *Verifies that the show proposal is marked as accepted*

**Refers to Acceptance Criteria:** US317.2.

````java
@Test
void acceptShouldSetStatusToAccepted() {
    ShowProposal proposal = createOpenProposal();
    completeShowProposal(proposal);
    proposal.test();
    proposal.addDocument(document);
    proposal.send();
    proposal.accept();
    assertEquals(ShowProposalStatus.ACCEPTED.toString(), proposal.status());
}
````

## 5. Implementation

**AcceptProposalController**

````java
public class AcceptProposalController {
    private final AuthorizationService authz;
    private final ShowProposalManagementService showProposalSvc;
    private final CustomerManagementService customerSvc;
    
    public AcceptProposalController(){
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();
        ShowProposalRepository showProposalRepository = PersistenceContext.repositories().showProposals();

        this.authz = AuthzRegistry.authorizationService();
        this.customerSvc = new CustomerManagementService(new CustomerBuilder(), customerRepository);
        this.showProposalSvc = new ShowProposalManagementService(new ShowProposalBuilder(), showProposalRepository);

    }

    public Iterable<Customer> getAllCustomers() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return customerSvc.allCustomers();
    }

    public Iterable<ShowProposal> getSentShowProposals(Customer customer) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return showProposalSvc.proposalsByCustomerAndStatus(customer, "SENT");
    }

    public boolean acceptProposal(ShowProposal proposal) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        try{
            showProposalSvc.acceptProposal(proposal);
            return true;
        }catch (IllegalArgumentException e){
            return false;
        }
    }

}
````

**ShowProposalManagementService**

````java
public class ShowProposalManagementService {
    private final ShowProposalRepository proposalRepository;
    private final ShowProposalBuilder proposalBuilder;


    public ShowProposalManagementService(ShowProposalBuilder proposalBuilder, ShowProposalRepository proposalRepository) {
        this.proposalBuilder = proposalBuilder;
        this.proposalRepository = proposalRepository;
    }

    public Iterable<ShowProposal> proposalsByCustomerAndStatus(Customer customer, String status) {
        return proposalRepository.findShowByCustomerAndStatus(customer.identity().toString(), status);
    }

    public ShowProposal acceptProposal(ShowProposal proposal) {
        proposal.accept();
        return this.proposalRepository.save(proposal);
    }
}
````

**ShowProposal**

````java
public class ShowProposal implements AggregateRoot<Long> {

    private Long id;

    private ShowPlace place;

    private ShowDuration duration;

    private ShowDate date;

    private ShowDroneQtd droneQtd;

    private ShowProposalStatus status;

    private ShowProposalTemplate template;

    private ShowRequest showRequest;

    private Set<FigureEntry> figureEntries = new HashSet<>();
    ;

    private ShowProposalVideo video;

    private List<DroneModelEntry> modelEntries = new ArrayList<>();

    private ShowProposalDocument document;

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

    public void accept() {
        if (!status.isSent()) throw new IllegalStateException("Only sent proposals can be accepted.");
        this.status = ShowProposalStatus.ACCEPTED;
    }

    public boolean isAccepted() {
        return this.status.isAccepted();
    }
}
````

## 6. Integration/Demonstration

*In this section the team should describe the efforts realized in order to integrate this functionality with the other parts/components of the system*

*It is also important to explain any scripts or instructions required to execute an demonstrate this functionality*

## 7. Observations

*This section should be used to include any content that does not fit any of the previous sections.*

*The team should present here, for instance, a critical prespective on the developed work including the analysis of alternative solutioons or related works*

*The team should include in this section statements/references regarding third party works that were used in the development this work.*