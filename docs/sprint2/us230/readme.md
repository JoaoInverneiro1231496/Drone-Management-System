# US 230 - Show Request


## 1. Context

*This feature represents one of the core functionalities for the Shodrone system as it initiates the business
process of planning and producing costumized drone shows for costumers.*

## 2. Requirements

"**US230** As a CRM Collaborator, I want to register a show request."

**Client Specifications:**
> **Question:** Um cliente pode pedir dois show requests na mesma data e hora? Se sim, podem também ser na mesma geolocalização?
> 
> > **Answer:** Não há nada nos requisitos que o impeça.

> **Question:** Existe algum atributo do show request que o identifique unicamente no negócio?
>
> > **Answer:** Cada show request terá provavelmente um número ou um código. Uma prática usual é numerar sequencialmente os show requests dentro do mesmo ano (e.g. 22/2025).

> **Question:** Tendo em conta que o Show request terá que ter informação acerca da localização do espetáculo, o cliente deseja implementar regras de negócio para este campo?
> Por exemplo:
> - existem zonas de exclusão aérea, onde não é permitido tráfego aéreo
> - existem zonas onde não são permitidos drones.
>
> > **Answer:** O local terá uma localização, incluindo altitude, porque esta última pode afetar o funcionamento dos drone. Nada mais.

> **Question:** Como é que os show requests são identificados no sistema, ou seja, quando se pesquisa por um show request por exemplo, pesquisa-se pelo cliente ou outra coisa?
>
> > **Answer:** Seria interessante conseguir pesquisar por cliente e/ou intervalo de datas e/ou CRM Colaborator. Ou seja, qualquer combinação dos três.

> **Question:** Podemos considerar que o "status", quer do "show request" quer do "show proposal", tem valores definidos, podendo ser selecionados, ou que é introduzido pelo utilizador? Se forem valores definidos, os seguintes podem ser utilizados? Valores para "show proposal": "Accepted", "Waiting for response", "Rejected"; Valores para "show request": "Accepted"(Foi aceite pelo "CRM Collaborator" e o proposal irá ser pensado e enviado), "Rejected"(O request não será realizado).
>
> > **Answer:** O que pode fazer sentido num show request? É criado duma vez (num estado válido) ou de forma incremental? Talvez seja mais fácil considerar que é criado duma vez.
> É dito nos requisitos que muda de estado quando há uma proposta aceite.
> Não é dito mais nada.

> **Question:** Na seção 3.1.4 "Show Request" do enunciado, é mencionado que um pedido de espetáculo inclui um "Time" ("A show request includes the customer, place, Time..."). Gostaria de esclarecer se este "Time" refere-se apenas a um horário específico ou se inclui também uma data. Poderia esclarecer esse ponto?
>
> > **Answer:** É de esperar que o cliente indique ao CRM Collaborator uma data e uma hora/instante para o show.

**Acceptance Criteria:**

- US230.1 The system must allow the CRM Collaborator to input and save show request details including:
    * Customer
    * Place
    * Time
    * Number of drones requested
    * Duration
    * Description document (Sequence of figure from the catalogue or request of new figures)
    * Customer's exclusivity requirements
    * Author of the request
    * History

- US230.2. A history entry should be created when the show request is registered.
- US230.3. The system should validate mandatory fields before allowing the submission of a show request.

**Dependencies/References:**

- This user story depends on **US 210 - Authentication and authorization**, as the collaborator needs to be registered and authenticated in the system in order to be allowed to create the show request.
- This User story depends on **US 220 - Register a customer**, as there needs to exist a customer to associate with a show request.


## 3. Analysis

*To properly design the Show Request feature, we analyzed the full flow of how a drone show is initiated within Shodrone. The feature serves as the entry point for several downstream processes*


### Relevant Domain Model Excerpt
**Show Request Aggregate:** Show Request creation

![Domain Model Excerpt](domain%20model%20excerpt.svg)

### System Sequence Diagram

![System Sequence Diagram](system%20sequence%20diagram.svg)



## 4. Design

*This section outlines the solution design for implementing the Show Request registration functionality.*

### 4.1. Realization

![Sequence Diagram](sequence%20diagram.svg) 

![Sequence Diagram Get Customers](sequence%20diagram%20get%20customers.svg)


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
- Builder

### 4.4. Acceptance Tests

**Test 1:** *Verifies that a `Show Request` is created successfully with a history entry*

**Refers to Acceptance Criteria:** US230.2


````java
@Test
void showRequestShouldBeCreatedSuccessfully() {
  ShowRequest showRequest = new ShowRequest(customer, place, duration, date, droneQtd, descriptionFile, membership, user);

  assertEquals(customer, showRequest.getCustomer());
  assertEquals(place, showRequest.getPlace());
  assertEquals(duration, showRequest.getDuration());
  assertEquals(date, showRequest.getRequestDate());
  assertEquals(ShowRequestStatus.PENDING, showRequest.getStatus());
  assertNotNull(showRequest.getHistory()); // Checks if the history isn't null
}
````

**Test 2** *Verifies that a `Show Request` is created successfully with the builder*

**Refers to Acceptance Criteria:** US230.1

````java
@Test
void buildWithAllValueObjectsShouldCreateShowRequest() {
  ShowRequest showRequest = new ShowRequestBuilder().
          withCustomer(customer).
          withDate(date).
          withPlace(place).
          withDuration(duration).
          withDroneQtd(droneQtd).
          withDescriptionFile(descriptionFile).
          withShodroneUser(user).
          withCustomerMembership(CustomerMembership.REGULAR).
          build();

  assertNotNull(showRequest);
  assertEquals(customer, showRequest.getCustomer());
  assertEquals(place, showRequest.getPlace());
  assertEquals(duration, showRequest.getDuration());
  assertEquals(date, showRequest.getRequestDate());
  assertEquals(droneQtd, showRequest.getDroneQtd());
  assertEquals(descriptionFile, showRequest.getDescriptionFile());
  assertEquals(user, showRequest.getShodroneUser());
}
````

**Test 3** *Ensures that the build fails when there are missing mandatory fields*

````java
@Test
void buildShouldFailWhenMissingMandatoryFields() {
  ShowRequestBuilder showRequest = new ShowRequestBuilder().
          withCustomer(customer).
          withDuration(duration).
          withDroneQtd(droneQtd).
          withDate(date).
          withDescriptionFile(descriptionFile).
          withCustomerMembership(CustomerMembership.REGULAR);

  assertThrows(IllegalArgumentException.class, showRequest::build);
}
````

**Test 4** *Ensures the validation of date (Example : `Show Date`)*

**Refers to Acceptance Criteria:** US230.3


````java
@Test
void invalidDateFormatShouldThrowException() {
  assertThrows(DateTimeParseException.class, () -> ShowDate.valueOf("30-08-2025", "15:00"));
}
````


## 5. Implementation

**RegisterShowRequestController:**

```java
public class RegisterShowRequestController {
    private final AuthorizationService authz;
    private final ShowRequestManagementService showRequestManagementService;
    private final CustomerManagerService customerManagerService;


    public RegisterShowRequestController() {
        ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();
        ShodroneUserRepository shodroneUserRepository = PersistenceContext.repositories().shodroneUsers();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();

        this.authz = AuthzRegistry.authorizationService();
        this.showRequestManagementService = new ShowRequestManagementService(new ShowRequestBuilder(), showRequestRepository, shodroneUserRepository);
        this.customerManagerService = new CustomerManagerService(new CustomerBuilder(), customerRepository);
    }

    public Iterable<Customer> getListOfCustomers(){
        return customerManagerService.allCustomers();
    }

    public boolean registerShowRequest(Customer customer, String address, int height, int duration, String date, String time, int droneQtd, String descriptionFile, CustomerMembership customerMembership) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        SystemUser author = authz.session().get().authenticatedUser();

        try {
            showRequestManagementService.registerShowRequest(customer, address, height, duration, date, time, droneQtd, descriptionFile, customerMembership, author);
            return true;
        }catch(IllegalArgumentException e) {
            return false;
        }
    }
}
````

**ShowRequestManagementService:**

```java
public class ShowRequestManagementService {
    private final ShowRequestBuilder showRequestBuilder;
    private final ShowRequestRepository showRequestRepository;

    private final ShodroneUserRepository shodroneUserRepository;

    public ShowRequestManagementService(ShowRequestBuilder showRequestBuilder, ShowRequestRepository showRequestRepository, ShodroneUserRepository shodroneUserRepository) {
        this.showRequestBuilder = showRequestBuilder;
        this.showRequestRepository = showRequestRepository;
        this.shodroneUserRepository = shodroneUserRepository;
    }

    public ShodroneUser getShodroneUser(SystemUser systemUser) {
        return this.shodroneUserRepository.findBySystemUser(systemUser);
    }


    public ShowRequest registerShowRequest(Customer customer, String address, int height, int duration, String date, String time, int droneQtd, String descriptionFile, CustomerMembership customerMembership, SystemUser systemUser) {
        this.showRequestBuilder.withCustomer(customer).withPlace(address, height).withDuration(duration).withDate(date, time).withDroneQtd(droneQtd).withDescriptionFile(descriptionFile).withCustomerMembership(customerMembership).withShodroneUser(getShodroneUser(systemUser));
        ShowRequest showRequest = this.showRequestBuilder.build();
        return this.showRequestRepository.save(showRequest);
    }
}    
````

**CustomerBuilder:**

```java
public class ShowRequestBuilder implements DomainFactory<ShowRequest>{
    private Customer customer;
    private ShowPlace place;
    private ShowDuration duration;
    private ShowDate date;
    private ShowDroneQtd droneQtd;
    private ShowRequestDescriptionFile descriptionFile;
    private CustomerMembership customerMembership;
    private ShodroneUser shodroneUser;

    public ShowRequestBuilder withCustomer(Customer customer) {
        Preconditions.nonNull(customer);
        this.customer = customer;
        return this;
    }

    public ShowRequestBuilder withPlace(ShowPlace place) {
        Preconditions.nonNull(place);
        this.place = place;
        return this;
    }

    public ShowRequestBuilder withPlace(String address, int height) {
        this.place = ShowPlace.valueOf(Address.valueOf(address), height);
        return this;
    }

    public ShowRequestBuilder withDuration(ShowDuration duration) {
        Preconditions.nonNull(duration);
        this.duration = duration;
        return this;
    }
    
    public ShowRequestBuilder withDuration(int minutes) {
        this.duration = ShowDuration.valueOf(minutes);
        return this;
    }
    
    public ShowRequestBuilder withDate(ShowDate date) {
        Preconditions.nonNull(date);
        this.date = date;
        return this;
    }
    
    public ShowRequestBuilder withDate(String date, String time) {
        this.date = ShowDate.valueOf(date, time);
        return this;
    }
    
    public ShowRequestBuilder withDroneQtd(ShowDroneQtd droneQtd) {
        Preconditions.nonNull(droneQtd);
        this.droneQtd = droneQtd;
        return this;
    }
    
    public ShowRequestBuilder withDroneQtd(int qtd){
        this.droneQtd = ShowDroneQtd.valueOf(qtd);
        return this;
    }

    public ShowRequestBuilder withDescriptionFile(ShowRequestDescriptionFile descriptionFile) {
        Preconditions.nonNull(descriptionFile);
        this.descriptionFile = descriptionFile;
        return this;
    }
    
    public ShowRequestBuilder withDescriptionFile(String descriptionFile) {
        this.descriptionFile = ShowRequestDescriptionFile.valueOf(descriptionFile);
        return this;
    }
    
    public ShowRequestBuilder withCustomerMembership(CustomerMembership customerMembership) {
        Preconditions.nonNull(customerMembership);
        this.customerMembership = customerMembership;
        return this;
    }

    public ShowRequestBuilder withShodroneUser(ShodroneUser shodroneUser) {
        Preconditions.nonNull(shodroneUser);
        this.shodroneUser = shodroneUser;
        return this;
    }
    
    @Override
    public ShowRequest build() {
        return new ShowRequest(this.customer,this.place,this.duration,this.date,this.droneQtd,this.descriptionFile,this.customerMembership,this.shodroneUser);
    }
}
````

**Show Request:**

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

    public Customer getCustomer() {
        return customer;
    }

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

### Main Commits

> **08/05/2025 03:45** feat: Added the ShowRequest to the domain
>
>
> - Added the core entity (Show Request) to the domain.
> - At this point, all value objects associated with the show request have been created.

> **10/05/2025 17:37** feat: Updated the ShowRequestController to use the Service
>
>
> - Added most of the application logic. 
> - Added a ``Controller`` to manage the registration.
> - Implemented a ``ShowRequestManagementService`` to communicate with the domain layer.
> - Added a ``ShowRequestBuilder`` to instantiate the Show Request objects
> - Implemented the ``Repository``

> **12/05/2025 23:05** feat: Added the UI
>
>
> - Added the presentation layer.

## 6. Integration/Demonstration

*In this section the team should describe the efforts realized in order to integrate this functionality with the other parts/components of the system*

*It is also important to explain any scripts or instructions required to execute an demonstrate this functionality*

## 7. Observations

*This section should be used to include any content that does not fit any of the previous sections.*

*The team should present here, for instance, a critical prespective on the developed work including the analysis of alternative solutioons or related works*

*The team should include in this section statements/references regarding third party works that were used in the development this work.*