# US 220 - Register customer

## 1. Context

The client has requested the implementation of a customer registration feature, similar to US211 (User Registration). 
This functionality must support both manual registration and a bootstrap-based setup process. 
Additionally, the system should automatically register a customer representative during the customer creation process.

## 2. Requirements

"**US220** As a CRM Collaborator, I want to register a customer, and that the system automatically creates a costumer representative for that customer."

- Implement a customer registration system that supports both manual and automated (bootstrap) creation methods.
- Extend the registration interface from **US211** to automatically create a customer representative using the details provided during customer registration.

**Client Specifications:**

> **Question:** Pode esclarecer melhor o que seria o sistema criar automaticamente um represente para o costumer? Um represente com dados fictios que posteriormente será alterado?
> 
> > **Answer:** Na UI que implementar para criar um customer terá também de pedir os dados do representante.

> **Question:** Ao registar um customer, é para colocá-lo com o estado de Created, ou damos ao utilizador a opção de escolher exibindo todos os possiveis visto não haver nenhuma us que permite a sua alteração.
>
> > **Answer:** Quanto aos estados para um novo cliente, ninguém cria um novo cliente nos estados "deleted" ou "infringement". Não faz sentido. Portanto, terá mesmo de ser "created".
Quanto ao tipo de cliente, i.e. "Regular" ou "VIP", pode ser uma escolha de quem está a criar o cliente. Mas se criarem como "regular" também não há qualquer problema.

**Acceptance Criteria:**

- **US220.1** The password requirements must comply with **US211.4** and any additional constraints defined in **US211.5**.
- **US220.2** A customer representative must be automatically created and persisted in the system when a customer is registered.
- **US220.3** A newly registered customer must be assigned the status "Created" by default.
- **US220.4** The UI must require input for the representative's information during customer registration.

**Dependencies/References:**

- The bootstrap process for creating both customers and their representatives must be included to support automated initialization.

## 3. Analysis

The team decided to allow the CRM Collaborator to select the customer type, either "Regular" or "VIP", during the registration process.

### Relevant Domain Model Excerpts

**User Aggregate:** User creation

![Domain Model Excerpt 1](domain%20model%20excerpt1.svg)

**Costumer Aggregate:** Costumer and Costumer Representative creation

![Domain Model Excerpt 2](domain%20model%20excerpt2.svg)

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
- Factory
- Builder

### 4.4. Acceptance Tests

**Test 1:** Verifies that a `Customer` built with the `CustomerBuilder` including a representative is created successfully.

**Refers to Acceptance Criteria:** US220.2

````java
@Test
void buildCustomerWithRepresentative() {
    Customer customer = new CustomerBuilder()
            .withName(name)
            .withAddress(address)
            .withVAT(vat)
            .withMembership(membership)
            .withRepresentative(user, representativePosition)
            .build();

    assertEquals(1, customer.representatives().size());
}
````

**Test 2:** Ensures that attempting to build a `Customer` without all mandatory fields results in an exception.

````java
@Test
void buildShouldThrowIfMandatoryFieldsMissing() {
    CustomerBuilder builder = new CustomerBuilder();

    assertThrows(IllegalArgumentException.class, builder::build);

    // Setting name only
    assertThrows(IllegalArgumentException.class, () ->
            builder.withName(name).build()
    );

    // Setting name and address
    assertThrows(IllegalArgumentException.class, () ->
            builder.withName(name)
                    .withAddress(address)
                    .build()
    );

    // Setting name, address, VAT
    assertThrows(IllegalArgumentException.class, () ->
            builder.withName(name)
                    .withAddress(address)
                    .withVAT(vat)
                    .build()
    );
}
````

**Test 3:** Validates that a `Customer` created using the basic constructor is initialized with the correct values and default status `CREATED`.

**Refers to Acceptance Criteria:** US220.3

````java
@Test
void customerShouldBeCreatedWithBasicConstructor() {
    Customer customer = new Customer(name, address, vat, membership);

    assertEquals(name, customer.name());
    assertEquals(address, customer.address());
    assertEquals(vat, customer.identity());
    assertEquals(membership, customer.membership());
    assertEquals(CustomerStatus.CREATED, customer.status()); // Check if the customer has the "created" status by default
    assertTrue(customer.representatives().isEmpty());
}
````

**Test 4:** Checks that a `Customer` is successfully created with a set of representatives.

**Refers to Acceptance Criteria:** US220.2

````java
@Test
void customerShouldBeCreatedWithRepresentatives() {
    Set<Representative> reps = Set.of(representative);
    Customer customer = new Customer(name, address, vat, membership, reps);

    assertEquals(1, customer.representatives().size());
    assertTrue(customer.representatives().contains(representative));
}
````

**Test 5:** Verifies that a `Representative` can be instantiated with valid data.

````java
@Test
void createValidRepresentativeShouldSucceed() {
    ShodroneUser user = getDummyShodroneUser("email@example.com");
    RepresentativePosition position = RepresentativePosition.valueOf("Manager");

    Representative representative = new Representative(user, position);

    assertEquals(position, representative.position());
    assertEquals(user, representative.shodroneUser());
}
````

**Test 6:** Ensures that the `RepresentativeFactory` correctly creates a `Representative` from valid data.

````java
@Test
void createValidDataShouldCreateRepresentative() {
    ShodroneUser user = getDummyShodroneUser();
    Representative rep = RepresentativeFactory.makeRepresentative(user, "Manager");

    assertNotNull(rep);
    assertEquals(user, rep.shodroneUser());
    assertEquals("Manager", rep.position().toString());
}
````

## 5. Implementation

**RegisterCustomerController:**

```java
public class RegisterCustomerController {
    private final AuthorizationService authz;
    private final ShodroneUserService shodroneUserSvc;
    private final CustomerManagerService customerSvc;

    public RegisterCustomerController() {
        UserManagementService userSvc = AuthzRegistry.userService();
        ShodroneUserRepository userRepository = PersistenceContext.repositories().shodroneUsers();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();
        this.authz = AuthzRegistry.authorizationService();
        this.shodroneUserSvc = new ShodroneUserService(userSvc, userRepository);
        this.customerSvc = new CustomerManagerService(new CustomerBuilder(), customerRepository);
    }

    public boolean makeRepresentative(String firstName, String lastName, String email, String password, String phoneNumber, String position) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        try{
            Set<Role> roles = new HashSet<>();
            roles.add(ShodroneRoles.CUSTOMER);

            // Create the shodrone user
            ShodroneUser shodroneUser = shodroneUserSvc.registerShodroneUser(firstName, lastName, email, password, phoneNumber, roles);

            // Assign as representative
            return customerSvc.addRepresentative(shodroneUser, position);
        }catch (IllegalArgumentException e){
            return false;
        }
    }
    
    public boolean registerCustomer(String customerName, String address, String vat, CustomerMembership membership) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        try{
            // Register the customer
            customerSvc.registerCustomer(customerName, address, vat, membership);
            return true;
        }catch (IllegalArgumentException e){
            return false;
        }
    }
}
````

**CustomerManagerService:**

```java
public class CustomerManagerService {
    private final CustomerBuilder customerBuilder;
    private final CustomerRepository customerRepository;

    public CustomerManagerService(CustomerBuilder customerBuilder, CustomerRepository customerRepository) {
        this.customerBuilder = customerBuilder;
        this.customerRepository = customerRepository;
    }

    public boolean addRepresentative(ShodroneUser user, String position) {
        try{
            this.customerBuilder.withRepresentative(user, position);
            return true;
        }catch (IllegalArgumentException e){
            return false;
        }
    }

    public Customer registerCustomer(String customerName, String address, String vat, CustomerMembership membership) {
        this.customerBuilder.withName(customerName).withAddress(address).withVAT(vat).withMembership(membership);
        Customer customer = customerBuilder.build();
        return this.customerRepository.save(customer);
    }
}
````

**CustomerBuilder:**

```java
public class CustomerBuilder implements DomainFactory<Customer> {
    private CustomerName name;
    private Address address;
    private VATNumber vat;
    private CustomerMembership membership;
    private Set<Representative> representatives = new HashSet<>();

    public CustomerBuilder withRepresentative(ShodroneUser shodroneUser, String position) {
        Representative representative = RepresentativeFactory.makeRepresentative(shodroneUser, position);
        this.representatives.add(representative);
        return this;
    }

    public CustomerBuilder withRepresentative(Representative representative) {
        Preconditions.nonNull(representative);
        this.representatives.add(representative);
        return this;
    }

    public CustomerBuilder withRepresentatives(Set<Representative> representatives) {
        Preconditions.nonNull(representatives);
        this.representatives.addAll(representatives);
        return this;
    }

    public CustomerBuilder withName(String name) {
        this.name = CustomerName.valueOf(name);
        return this;
    }

    public CustomerBuilder withName(CustomerName name) {
        Preconditions.nonNull(name);
        this.name = name;
        return this;
    }

    public CustomerBuilder withAddress(String address) {
        this.address = Address.valueOf(address);
        return this;
    }

    public CustomerBuilder withAddress(Address address) {
        Preconditions.nonNull(address);
        this.address = address;
        return this;
    }

    public CustomerBuilder withVAT(String vatNumber) {
        this.vat = VATNumber.valueOf(vatNumber);
        return this;
    }

    public CustomerBuilder withVAT(VATNumber vatNumber) {
        Preconditions.nonNull(vatNumber);
        this.vat = vatNumber;
        return this;
    }

    public CustomerBuilder withMembership(CustomerMembership membership) {
        Preconditions.nonNull(membership);
        this.membership = membership;
        return this;
    }

    @Override
    public Customer build() {
        return new Customer(this.name, this.address, this.vat, this.membership, this.representatives);
    }
}
````

**RepresentativeFactory:**

```java
public class RepresentativeFactory {
    
    public static Representative makeRepresentative(ShodroneUser user, String representativePosition) {
        RepresentativePosition position = RepresentativePosition.valueOf(representativePosition);
        return new Representative(user, position);
    }
}
````

**Representative:**

```java
@Entity
@Table(
        name = "T_REPRESENTATIVE"
)
public class Representative implements DomainEntity<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Embedded
    private RepresentativePosition position;
    
    @OneToOne(optional = false)
    private ShodroneUser shodroneUser;

    @Version
    private Long version;

    public Representative(final ShodroneUser shodroneUser, final RepresentativePosition position) {
        Preconditions.noneNull(shodroneUser, position);
        this.shodroneUser = shodroneUser;
        this.position = position;
    }
    
    protected Representative() {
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
````

**Customer:**

```java
@Entity
@Table(
        name = "T_CUSTOMER"
)
public class Customer implements AggregateRoot<VATNumber> {

    @EmbeddedId
    private VATNumber vat;

    @Embedded
    private CustomerName name;

    @Embedded
    private Address address;

    @Enumerated(EnumType.STRING)
    private CustomerMembership membership;

    @Enumerated(EnumType.STRING)
    private CustomerStatus status;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "customer_id", nullable = false)
    private Set<Representative> representatives = new HashSet<>();

    @Version
    private Long version;

    public Customer(CustomerName name, Address address, VATNumber vatNumber, CustomerMembership membership) {
        Preconditions.noneNull(name, address,vatNumber, membership);
        this.vat = vatNumber;
        this.name = name;
        this.address = address;
        this.membership = membership;

        this.status = CustomerStatus.CREATED;
    }

    public Customer(CustomerName name, Address address, VATNumber vatNumber, CustomerMembership membership, Set<Representative> representatives) {
        this(name, address, vatNumber, membership);
        Preconditions.nonNull(representatives);
        this.representatives.addAll(representatives);
    }

    protected Customer() {
        // for ORM only
    }

    public void addRepresentative(Representative representative) {
        Preconditions.nonNull(representative);
        representatives.add(representative);
    }

    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    @Override
    public VATNumber identity() {
        return this.vat;
    }
}
````

### Main Commits:

> **01/05/2025 23:51** feat: Added a customer and its representative to the domain
> 
> Defined the core domain entities related to the customer.
> 
> - Created all necessary value objects for the `Customer` and `Representative` entities.
> - Added the `Customer` entity to the domain layer.
> - Added the `Representative` entity to the domain layer.

> **06/05/2025 00:00** feat: Implemented the application layer for us220
> 
> Developed the application logic for registering a customer in the system.
> 
> - Added a controller to orchestrate the registration process.
> - Introduced `CustomerManagerService` to manage `Customer` entities.
> - Created `CustomerBuilder` to handle `Customer` instantiation.
> - Added `RepresentativeFactory` for creating new `Representative` instances.
> - Implemented a repository and persistence mechanism for `Customer`.

> **06/05/2025 01:12** feat: Implemented the presentation layer for us220
> 
> Built the presentation layer to support customer registration in the system.

## 6. Integration/Demonstration

- `CustomerManagerService` was introduced to decouple business logic from the controller, delegating responsibilities such as creation and persistence.

![Demonstration-1.png](demonstration-1.png)
![Demonstration-2.png](demonstration-2.png)

## 7. Observations

Since this feature reuses most of the functionality implemented in **US211 - Register Users**, the related class implementations are not shown in this file. 
Refer to the **US211** file for details if needed.