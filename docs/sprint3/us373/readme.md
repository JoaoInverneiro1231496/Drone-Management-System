# US 373 - Get show info

## 1. Context

The client has requested the implementation of a feature that allows customers to retrieve detailed information about a show, whether it is scheduled or has already occurred.

## 2. Requirements

"**US373** As a Customer, I want to get the details of a show (scheduled or in the past), including the drone models, figures, duration, etc."

- Enable customers to view comprehensive details of a show.

**Client Specifications:**

- None provided.

**Acceptance Criteria:**

- **US373.1** The system must return show details for both scheduled and past shows.
- **US373.2** Only customers with valid access should be able to retrieve this information.

**Dependencies/References:**

- This user story depends on **US 210 - Authentication and authorization**, as only authenticated and authorized customer representatives should access show information.
- This user story depends on **US 371 - Accept/reject proposal**, since a show must originate from an accepted proposal.

## 3. Analysis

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

**ShowInfoController:**

```java
public class ShowInfoController {
    private final AuthorizationService authz;
    private final CustomerManagementService customerSvc;
    private final ShowProposalManagementService showService;
    
    public ShowInfoController() {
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

        // Get the customer's shows
        return showService.shows(customer);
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

    public Iterable<ShowProposal> shows(Customer customer) {
        return proposalRepository.findShowByCustomer(customer.identity().toString());
    }
}
```

**CustomerManagementService:**

```java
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
```

### Main Commits:

> **01/06/2025 16:37** feat: Updated the domain layer for us373
> 
> Updated the `ShowProposal` and `Customer` with new methods to be used in the repository.

> **01/06/2025 16:57** feat: Implemented the application layer for us373
> 
> Developed the application logic for a customer to retrieve the associated shows.
> 
> - Added a controller to orchestrate the retrieval process.
> - Updated `ShowProposalManagementService` to add the necessary methods.
> - Updated `CustomerManagementService` to add the necessary methods.
> - Updated the repository and persistence mechanism for `ShowProposal` and `Customer`.

> **01/06/2025 17:56** feat: Implemented the presentation layer for us373
>
> Built the presentation layer to support the retrieval of shows of a customer.

## 6. Integration/Demonstration

![Demonstration-1.png](demonstration-1.png)

## 7. Observations

None.