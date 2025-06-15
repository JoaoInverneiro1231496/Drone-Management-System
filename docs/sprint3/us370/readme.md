# US 370 - Analyze a proposal


## 1. Context

*It addresses a new functional requirement of the system related to the customer representative accessing the generated show proposal file through the application, after being provided with a specific link or code.*

## 2. Requirements


**US 370** As a Customer Representative, I want to have access to a show proposal of mine in the App. I received
a link/code to download the file.

**Acceptance Criteria:**

- US370.1. The system must provide a unique download link or code associated with a specific show proposal.

- US370.2. The system must ensure that only authorized users can access their respective proposals.

**Dependencies/References:**

- This user story depends on **US 210 - Authentication and authorization**, as only authenticated and authorized customer representatives should access show information.
- This user story depends on **US310 - Create Show Proposal**, as the show proposal needs to be registered in the system in order for it to be shown.


## 3. Analysis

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

**Test 1:** Verifies that retrieves the provided address.

````java
@Test
void proposalShouldContainProvidedAddress() {
    ShowProposal proposal = createOpenProposal();
    assertEquals(place.getAddress().toString(), proposal.address());
}
````

**Test 2:** Verifies that retrieves the provided height.

````java
@Test
void proposalShouldContainProvidedHeight() {
    ShowProposal proposal = createOpenProposal();
    assertEquals(place.getHeight(), proposal.height());
}
````

**Test 3:** Verifies that retrieves the provided duration.

````java
@Test
void proposalShouldContainProvidedDuration() {
    ShowProposal proposal = createOpenProposal();
    assertEquals(duration.value(), proposal.duration());
}
````


**Test 4:** Verifies that retrieves the provided date.

````java
@Test
void proposalShouldContainProvidedDate() {
    ShowProposal proposal = createOpenProposal();
    assertEquals(date.dateToString(), proposal.date());
}
````

**Test 5:** Verifies that retrieves the provided time.

````java
@Test
void proposalShouldContainProvidedTime() {
    ShowProposal proposal = createOpenProposal();
    assertEquals(date.timeToString(), proposal.time());
}
````

**Test 6:** Verifies that retrieves the provided drone quantity.

````java
@Test
void proposalShouldContainProvidedDroneQuantity() {
    ShowProposal proposal = createOpenProposal();
    assertEquals(droneQtd.value(), proposal.droneQtd());
}
````

**Test 7:** Verifies that retrieves the provided template.

````java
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

## 5. Implementation

**ShowProposalInfoController**

````java
public class ShowProposalInfoController {
    private final AuthorizationService authz;
    private final CustomerManagementService customerSvc;
    private final ShowProposalManagementService showService;

    public ShowProposalInfoController() {
        ShowProposalRepository showRepository = PersistenceContext.repositories().showProposals();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();
        this.authz = AuthzRegistry.authorizationService();
        this.customerSvc = new CustomerManagementService(new CustomerBuilder(), customerRepository);
        this.showService = new ShowProposalManagementService(new ShowProposalBuilder(), showRepository);
    }

    public Iterable<ShowProposal> getProposals() {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CUSTOMER);

        // Get the system user
        SystemUser user = authz.session().get().authenticatedUser();

        // Get the customer associated with the user
        Customer customer = customerSvc.customerByUser(user);

        // Get the customer's scheduled shows
        return showService.proposalsByCustomerAndStatus(customer, "SENT");
    }

    public void accept(Long showProposalId) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CUSTOMER);

        showService.acceptProposal(showProposalId);
    }

    public void decline(Long showProposalId) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CUSTOMER);

        showService.declineProposal(showProposalId);
    }

    public String getDocument(Long showProposalId) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CUSTOMER);

        return showService.getDocumentByProposalId(showProposalId);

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
}
````

**CustomerManagementService**

````java
public class CustomerManagementService {
    private final CustomerBuilder customerBuilder;
    private final CustomerRepository customerRepository;

    public CustomerManagementService(CustomerBuilder customerBuilder, CustomerRepository customerRepository) {
        this.customerBuilder = customerBuilder;
        this.customerRepository = customerRepository;
    }

    public Customer customerByUser(SystemUser systemUser) {
        return customerRepository.findByUser(systemUser.email().toString());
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