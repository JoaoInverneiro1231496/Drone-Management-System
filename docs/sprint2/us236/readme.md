# US 236 - Edit Show Requests

## 1. Context

*This user story is part of the ongoing development of Shodrone's CRM features. It is a new feature intended to improve flexibility in managing show requests before they move into the proposal or production phase.*

## 2. Requirements


"**US 236** As CRM Collaborator, I want to edit a show requests of a client. Only show requests without a proposal can be edited."

**Client Specifications:**

- None provided.

**Acceptance Criteria:**

- US236.1. The system should allow the CRM Collaborators to edit a show request only if the request has no proposal associated.

- US236.2. Attempting to edit a show request that has an associated proposal should result in error.

- US236.3. A new history log entry must be created.

**Dependencies/References:**

- This user story depends on **US 230 - Show Request**, as there needs to exist show requests in the system in order to be possible to edit them.


## 3. Analysis

*Allowing edits on show requests is critical for flexibility, but permitting changes after proposal generation would risk inconsistencies between what was requested and what was proposed.*

### Relevant Domain Model Excerpt

**Show Request Aggregate:** Edits on a Show Request

![Domain Model Excerpt](domain%20model%20excerpt.svg)

### System Sequence Diagram

![System Sequence Diagram](system%20sequence%20diagram.svg)


## 4. Design

*This section describes the design for implementing the possibility to edit a show request*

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

Include here the main tests used to validate the functionality. Focus on how they relate to the acceptance criteria. May be automated or manual tests.

**Test 1:** *Verifies that trying to edit a ``Show Request`` with an accepted status should result in an error*

**Refers to Acceptance Criteria:** US236.2


```java
void showRequestShouldThrowWhenChangingAfterAccepted(){
    ShowRequest showRequest = new ShowRequest(customer, place, duration, date, droneQtd, descriptionFile, membership, user);

    showRequest.changeStatusToAccepted();

    assertThrows(IllegalArgumentException.class, ()-> showRequest.changeDate(ShowDate.valueOf("25/11/2025", "21:00")));
    assertThrows(IllegalArgumentException.class, ()-> showRequest.changeDuration(ShowDuration.valueOf(20)));
    assertThrows(IllegalArgumentException.class, ()-> showRequest.changePlace(ShowPlace.valueOf(Address.valueOf("newLoc"), 80)));
    assertThrows(IllegalArgumentException.class, ()-> showRequest.changeDroneQtd(ShowDroneQtd.valueOf(40)));
    assertThrows(IllegalArgumentException.class, ()-> showRequest.changeDescriptionFile(ShowRequestDescriptionFile.valueOf("newDescription.txt")));
}
````

**Test 2:** *Verifies that trying to edit a ``Show Request`` with a pending status should work*

```java
@Test
    void shouldAllowChangingDetailsWhenPending(){
        ShowRequest showRequest = new ShowRequest(customer, place, duration, date, droneQtd, descriptionFile, membership, user);

        ShowDate newDate = ShowDate.valueOf("25/11/2025", "21:00");
        ShowDuration newDuration = ShowDuration.valueOf(40);
        ShowPlace newPlace = ShowPlace.valueOf(Address.valueOf("New Location"), 120);
        ShowDroneQtd newQtd = ShowDroneQtd.valueOf(25);
        ShowRequestDescriptionFile newFile = ShowRequestDescriptionFile.valueOf("updated.txt");

        showRequest.changeDate(newDate);
        showRequest.changeDuration(newDuration);
        showRequest.changePlace(newPlace);
        showRequest.changeDroneQtd(newQtd);
        showRequest.changeDescriptionFile(newFile);

        assertEquals(newDate, showRequest.getRequestDate());
        assertEquals(newDuration, showRequest.getDuration());
        assertEquals(newPlace, showRequest.getPlace());
    }
````
**Test 3:** *Verifies that editing a ``Show Request`` should create a history entry*

**Refers to Acceptance Criteria:** US236.3

```java
@Test
    void shouldRecordHistoryEntries(){
        ShowRequest showRequest = new ShowRequest(customer, place, duration, date, droneQtd, descriptionFile, membership, user);
        int initialSize = showRequest.getHistoryList().size();

        showRequest.addHistoryEntry("Changed location ");
        showRequest.addHistoryEntry("Changed duration ");

        assertEquals(initialSize + 2, showRequest.getHistoryList().size());
        assertTrue(showRequest.getHistory().getDescription().contains("Changed duration"));
    }
````

## 5. Implementation

**EditShowRequestController**

```java
public class EditShowRequestController {
    private final AuthorizationService authz;
    private final ShowRequestManagementService showRequestManagementService;
    private final CustomerManagerService customerManagerService;
    private final FilterShowRequestService filterShowRequestService;


    public EditShowRequestController() {
        ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();
        ShodroneUserRepository shodroneUserRepository = PersistenceContext.repositories().shodroneUsers();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();

        this.authz = AuthzRegistry.authorizationService();
        this.showRequestManagementService = new ShowRequestManagementService(new ShowRequestBuilder(), showRequestRepository, shodroneUserRepository, customerRepository);
        this.customerManagerService = new CustomerManagerService(new CustomerBuilder(), customerRepository);
        this.filterShowRequestService = new FilterShowRequestService(showRequestRepository);
    }

    public Iterable<Customer> getListOfCustomers(){
        return customerManagerService.allCustomers();
    }

    public Iterable<ShowRequest> getShowRequests(Customer customer) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        Iterable<ShowRequest> showRequests = filterShowRequestService.getAllShowRequests();

        return FilterShowRequestService.filterShowRequests(showRequests, customer);
    }



    public boolean editShowRequest(ShowRequest showRequest, String address, int height, int duration, String date, String time, int droneQtd, String descriptionFile) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        try{
            showRequestManagementService.changeShowRequest(showRequest, address, height, duration, date, time, droneQtd, descriptionFile);
            return true;
        }catch (IllegalArgumentException e){
            System.out.println("Error editing show request: " + e.getMessage());
            return false;
        }
    }
}
````

**ShowRequestManagementService**

```java
public class ShowRequestManagementService {
    private final ShowRequestBuilder showRequestBuilder;
    private final ShowRequestRepository showRequestRepository;




    public ShowRequestManagementService(ShowRequestBuilder showRequestBuilder, ShowRequestRepository showRequestRepository, ShodroneUserRepository shodroneUserRepository, CustomerRepository customerRepository) {
        this.showRequestBuilder = showRequestBuilder;
        this.showRequestRepository = showRequestRepository;
    }


    public ShowRequest registerShowRequest(Customer customer, String address, int height, int duration, String date, String time, int droneQtd, String descriptionFile, CustomerMembership customerMembership, ShodroneUser shodroneUser) {
        this.showRequestBuilder.withCustomer(customer).withPlace(address, height).withDuration(duration).withDate(date, time).withDroneQtd(droneQtd).withDescriptionFile(descriptionFile).withCustomerMembership(customerMembership).withShodroneUser(shodroneUser);
        ShowRequest showRequest = this.showRequestBuilder.build();
        return this.showRequestRepository.save(showRequest);
    }

    public ShowRequest changeShowRequest(ShowRequest showRequest , String address, int height, int duration, String date, String time, int droneQtd, String descriptionFile) {

        String editedHistory = "";

        if(address != null && height != -1) {
            ShowPlace newPlace = ShowPlace.valueOf(Address.valueOf(address), height);
            showRequest.changePlace(newPlace);

            editedHistory += "Changed Show Place; ";
        }

        if(duration != -1) {
            ShowDuration newDuration = ShowDuration.valueOf(duration);
            showRequest.changeDuration(newDuration);

            editedHistory += "Changed Show Duration; ";
        }

        if(date != null && time != null) {
            ShowDate newDate = ShowDate.valueOf(date, time);
            showRequest.changeDate(newDate);

            editedHistory += "Changed Show Date; ";
        }

        if(droneQtd != -1) {
            ShowDroneQtd newDroneQtd = ShowDroneQtd.valueOf(droneQtd);
            showRequest.changeDroneQtd(newDroneQtd);

            editedHistory += "Changed Show DroneQtd; ";
        }

        if(descriptionFile != null) {
            ShowRequestDescriptionFile newDescriptionFile = ShowRequestDescriptionFile.valueOf(descriptionFile);
            showRequest.changeDescriptionFile(newDescriptionFile);

            editedHistory += "Changed Show Description File; ";
        }

        if(editedHistory != null) {
            showRequest.addHistoryEntry(editedHistory);
        }

        return this.showRequestRepository.save(showRequest);
    }
}
````

**ShowRequest**

```java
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

    /**
     * Protected no-arg constructor for JPA.
     */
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