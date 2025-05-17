# US 235 - List Show Requests of Client

## 1. Context

*This task is being developed as part of the core CRM features that support customer relationship tracking and show management.*


## 2. Requirements

"**US 235** As CRM Manager or CRM Collaborator, I want to list all show requests of a client."

**Client Specifications:**

- None provided. 

**Acceptance Criteria:**

- US235.1. The show request status information should be provided. 

- US235.2. The system must list all show requests associated with the selected client.

**Dependencies/References:**

- This user story depends on **US 230 - Show Request**, as there needs to exist show requests in the system associated with a costumer in order to list them.
- This user story depends on **US 220 - Register a customer**, as the said customer needs to be registered in the system in order to have show requests associated with them.


## 3. Analysis

### Relevant Domain Model Excerpt

**Show Request Aggregate:** Show Request

![Domain Model Excerpt 1](domain%20model%20excerpt1.svg)

**Customer Aggregate:** The customer associated to a show request

![Domain Model Excerpt 2](domain%20model%20excerpt2.svg)

### System Sequence Diagram

![System Sequence Diagram](system%20sequence%20diagram.svg)


## 4. Design

*This section describes the design for implementing the List Show Requests of Client functionality*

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
- Factory

### 4.4. Acceptance Tests

**Test 1:** *Verifies that the ``ShowRequest`` is created with a status to be presented to the user later*

**Refers to Acceptance Criteria:** US235.1

```java
@Test
void showRequestShouldBeCreatedSuccessfully() {
    ShowRequest showRequest = new ShowRequest(customer, place, duration, date, droneQtd, descriptionFile, membership, user);

    assertEquals(customer, showRequest.getCustomer());
    assertEquals(place, showRequest.getPlace());
    assertEquals(duration, showRequest.getDuration());
    assertEquals(date, showRequest.getRequestDate());
    assertEquals(ShowRequestStatus.PENDING, showRequest.getStatus()); // Checks if it has a status
    assertNotNull(showRequest.getHistory());
}
````

## 5. Implementation

**ListShowRequestController**

```java
public class ListShowRequestController {
    private final AuthorizationService authz;
    private final FilterShowRequestService filterShowRequestService;
    private final CustomerManagerService customerManagerService;

    public ListShowRequestController() {
        ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();

        this.authz = AuthzRegistry.authorizationService();
        this.filterShowRequestService = new FilterShowRequestService(showRequestRepository);
        this.customerManagerService = new CustomerManagerService(new CustomerBuilder(),customerRepository);
    }

    public Iterable<Customer> getAllCustomers() {
        return customerManagerService.allCustomers();
    }

    public Iterable<ShowRequest> getShowRequests(Customer customer) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        Iterable<ShowRequest> showRequests = filterShowRequestService.getAllShowRequests();

        return FilterShowRequestService.filterShowRequests(showRequests, customer);
    }
}
````

**FilterShowRequestService**

```java
public class FilterShowRequestService {
    private final ShowRequestRepository showRequestRepository;

    public FilterShowRequestService(ShowRequestRepository showRequestRepository) {
        this.showRequestRepository = showRequestRepository;
    }

    public Iterable<ShowRequest> getAllShowRequests() {
        return this.showRequestRepository.findAll();
    }

    public static List<ShowRequest> filterShowRequests(Iterable<ShowRequest> showRequests, Customer customer) {
        List<ShowRequest> filteredShowRequests = new ArrayList<>();

        for (ShowRequest showRequest : showRequests) {
            if(showRequest.getCustomer().sameAs(customer)){
                filteredShowRequests.add(showRequest);
            }
        }
        return filteredShowRequests;
    }
}
````

**ShowRequest**

```java
@Entity
@Table(
    name = "T_SHOWREQUEST"
)
public class ShowRequest implements AggregateRoot<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumns({
            @JoinColumn(name = "customer_vat_number", referencedColumnName = "vat_number")
    })
    private Customer customer;

    @Embedded
    private ShowPlace place;

    @Embedded
    private ShowDuration duration;

    @Enumerated(EnumType.STRING)
    private ShowRequestStatus status;

    @Embedded
    private ShowDate requestDate;

    @Embedded
    private ShowDroneQtd droneQtd;

    @Embedded
    private ShowRequestDescriptionFile descriptionFile;

    @Enumerated(EnumType.STRING)
    private CustomerMembership customerMembership;

    @ManyToOne
    private ShodroneUser shodroneUser;

    @ElementCollection
    private List<ShowRequestHistory> historyList = new ArrayList<>();

    @Version
    private Long version;
    
    public ShowRequest(Customer customer, ShowPlace place, ShowDuration duration, ShowDate requestDate, ShowDroneQtd droneQtd, ShowRequestDescriptionFile descriptionFile, CustomerMembership customerMembership, ShodroneUser shodroneUser) {
        Preconditions.noneNull(place, duration, requestDate, droneQtd, descriptionFile);

        this.customer = customer;
        this.place = place;
        this.duration = duration;
        this.status = ShowRequestStatus.PENDING;
        this.requestDate = requestDate;
        this.droneQtd = droneQtd;
        this.descriptionFile = descriptionFile;
        this.customerMembership = customerMembership;
        this.shodroneUser = shodroneUser;

        this.historyList.add(ShowRequestHistory.created());
    }

    protected ShowRequest() {}

    public Customer getCustomer() {
        return customer;
    }

    public ShowPlace getPlace() {return this.place;}

    public ShowDuration getDuration() {return this.duration;}

    public ShowRequestStatus getStatus() {return this.status;}

    public ShowDate getRequestDate() {return requestDate;}

    public ShowRequestHistory getHistory() {return this.historyList.get(historyList.size() - 1);}

    public List<ShowRequestHistory> getHistoryList() {return historyList;}

    public ShowDroneQtd getDroneQtd() {return droneQtd;}

    public ShowRequestDescriptionFile getDescriptionFile() {return descriptionFile;}

    public ShodroneUser getShodroneUser() {return shodroneUser;}

    public void changeDate(ShowDate newDate) {
        if(this.status == ShowRequestStatus.ACCEPTED) {
            throw new IllegalArgumentException("Show Request already accepted");
        }

        this.requestDate = newDate;
    }

    public void changeDuration(ShowDuration newDuration) {
        if(this.status == ShowRequestStatus.ACCEPTED) {
            throw new IllegalArgumentException("Show Request already accepted");
        }

        this.duration = newDuration;
    }

    public void changePlace(ShowPlace newPlace) {
        if(this.status == ShowRequestStatus.ACCEPTED) {
            throw new IllegalArgumentException("Show Request already accepted");
        }

        this.place = newPlace;
    }

    public void changeDroneQtd(ShowDroneQtd newDroneQtd) {
        if(this.status == ShowRequestStatus.ACCEPTED) {
            throw new IllegalArgumentException("Show Request already accepted");
        }

        this.droneQtd = newDroneQtd;
    }

    public void changeDescriptionFile(ShowRequestDescriptionFile newDescriptionFile) {
        if(this.status == ShowRequestStatus.ACCEPTED) {
            throw new IllegalArgumentException("Show Request already accepted");
        }

        this.descriptionFile = newDescriptionFile;
    }

    public void addHistoryEntry(String message) {
        historyList.add(ShowRequestHistory.edited(message));
    }

    public void changeStatusToAccepted() {
        this.status = ShowRequestStatus.ACCEPTED;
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
````

## 6. Integration/Demonstration

*In this section the team should describe the efforts realized in order to integrate this functionality with the other parts/components of the system*

*It is also important to explain any scripts or instructions required to execute an demonstrate this functionality*

## 7. Observations

*This section should be used to include any content that does not fit any of the previous sections.*

*The team should present here, for instance, a critical prespective on the developed work including the analysis of alternative solutioons or related works*

*The team should include in this section statements/references regarding third party works that were used in the development this work.*