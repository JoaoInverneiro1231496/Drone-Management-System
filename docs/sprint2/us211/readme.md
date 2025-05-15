# US 211 - Register users

## 1. Context

The client has requested the implementation of a user registration feature that allows for both manual registration and a bootstrap-based setup process. This feature is intended for registering backoffice users.

## 2. Requirements

"**US211** As Administrator, I want to be able to register users of the backoffice."

- Develop a user registration system that supports both manual and bootstrap-based user creation.
- The registration process must validate key user inputs, including email, phone number, and password.

**Client Specifications:**

> **Question:**  Password tem algum requisito? Por exemplo minimo de caracteres, etc..
>
> > **Answer:** Cada grupo pode definir os requisitos mínimos para a password.

**Acceptance Criteria:**

- **US211.1** The email must be in a valid format and belong to the Shodrone domain (i.e., ending in @shodrone.com).
- **US211.2** By default, a newly registered user should be assigned an "active" status.
- **US211.3** The phone number must comply with international formatting standards (e.g., +351912345678).
- **US211.4** Passwords must meet the following minimum criteria:

  - At least 8 characters in length
  - Include at least one uppercase letter
  - Include at least one lowercase letter
  - Include at least one digit
- **US211.5** The password must be hashed before being stored in the database.

**Dependencies/References:**

- This user story depends on **US 210 - Authentication and authorization**, as the administrator must be authenticated and authorized to access the registration feature.
- The bootstrap process for registering users must also be implemented as part of this requirement to facilitate automated setup.

## 3. Analysis

The registration feature was designed to support both manual user creation and bootstrap processes. 
Password strength rules were defined by the team to strike a balance between security and usability.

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
- Factory

### 4.4. Acceptance Tests

**Test 1:** Verifies that a `ShodroneUser` is correctly created with a valid `SystemUser` and `PhoneNumber`, and that its internal fields are properly assigned.

````java
@Test
void createValidShodroneUser() {
  SystemUser user = getDummyUser("email@example.com");
  PhoneNumber phoneNumber = getDummyPhoneNumber();

  ShodroneUser shodroneUser = new ShodroneUser(user, phoneNumber);

  assertNotNull(shodroneUser);

  assertEquals(user, shodroneUser.systemUser());
  assertEquals(phoneNumber, shodroneUser.phoneNumber());
}
````

**Test 2:** Ensures that a newly created `ShodroneUser` has the `active` status set by default.

**Refers to Acceptance Criteria:** US211.2

````java
@Test
void createValidShodroneUserWithDefaultStatus() {
  SystemUser user = getDummyUser("email@example.com");
  PhoneNumber phoneNumber = getDummyPhoneNumber();

  ShodroneUser shodroneUser = new ShodroneUser(user, phoneNumber);

  assertNotNull(shodroneUser);
  assertTrue(shodroneUser.systemUser().isActive()); // Check if the user has the "active" status by default
}
````

**Test 3:** Checks that a valid phone number string is properly accepted.

**Refers to Acceptance Criteria:** US211.3

````java
@Test
void validPhoneNumberShouldBeCreatedAndNormalized() {
  String rawNumber = "+351 912-345-678";
  PhoneNumber phoneNumber = PhoneNumber.valueOf(rawNumber);

  assertEquals("+351912345678", phoneNumber.toString());
}
````

**Test 4:** Ensures that an invalid phone number format is not accepted.

**Refers to Acceptance Criteria:** US211.3

````java
@Test
void invalidPhoneNumberShouldThrowException() {
  assertThrows(IllegalArgumentException.class, () -> PhoneNumber.valueOf("123456789"));
}
````

**Test 5:** Confirms that a password with at least one digit, one uppercase letter, and a minimum length of 8 characters is accepted.

**Refers to Acceptance Criteria:** US211.4

````java
@Test
void ensurePasswordHasAtLeastOneDigitOneCapitalAnd8CharactersLong() {
  assertTrue(subject.isSatisfiedBy("abCfefgh1"));
}
````

**Test 6 - 9:** Validates that passwords that don't follow the minimum password criteria are rejected.

**Refers to Acceptance Criteria:** US211.4

````java
@Test
void ensurePasswordsSmallerThan8CharactersAreNotAllowed() {
  assertFalse(subject.isSatisfiedBy("Ab1c"));
}

@Test
void ensurePasswordsWithoutDigitsAreNotAllowed() {
  assertFalse(subject.isSatisfiedBy("Abcefghijkl"));
}

@Test
void ensurePasswordsWithoutCapitalLetterAreNotAllowed() {
  assertFalse(subject.isSatisfiedBy("abcefghi1"));
}

@Test
void ensurePasswordsWithoutLowerCaseLetterAreNotAllowed() {
  assertFalse(subject.isSatisfiedBy("ABCDEFGHI1"));
}
````

**Test 10:** Verifies that a password is successfully encoded. 

**Refers to Acceptance Criteria:** US211.5

````java
@Test
void encodeShouldReturnNonNullHash() {
  String rawPassword = "MySecurePass123";
  String encoded = hasher.encode(rawPassword);

  assertNotNull(encoded);
  assertNotEquals(rawPassword, encoded);
}
````

## 5. Implementation

**RegisterUserController:**

```java
public class RegisterUserController {
  private final AuthorizationService authz;
  private final ShodroneUserService shodroneUserSvc;

  public RegisterUserController() {
    UserManagementService userSvc = AuthzRegistry.userService();
    ShodroneUserRepository userRepository = PersistenceContext.repositories().shodroneUsers();
    this.authz = AuthzRegistry.authorizationService();
    this.shodroneUserSvc = new ShodroneUserService(userSvc, userRepository);
  }
  
  public Role[] getRoleTypes(){
    return ShodroneRoles.nonCostumerValues();
  }
  
  public boolean registerUser(String firstName, String lastName, String email, String password, String phoneNumber, Set<Role> roles){

    // Ensure the user performing the action has the proper privileges
    authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

    // Ensure the email is valid for the organization's domain
    Preconditions.ensure(email.toLowerCase().endsWith("@shodrone.com"), "The email address must belong to the Shodrone domain (i.e., end with @shodrone.com)");

    try{
      // Delegate to the service layer for user creation logic
      shodroneUserSvc.registerShodroneUser(firstName, lastName, email, password, phoneNumber, roles);
      return true;
    }catch (IllegalArgumentException e){
      return false;
    }
  }
}
````

**ShodroneUserService:**

```java
public class ShodroneUserService {
  private final UserManagementService userSvc;
  private final ShodroneUserRepository userRepository;
  
  public ShodroneUserService(final UserManagementService userSvc, final ShodroneUserRepository userRepository) {
    this.userSvc = userSvc;
    this.userRepository = userRepository;
  }
  
  public ShodroneUser registerShodroneUser(String firstName, String lastName, String email, String password, String phoneNumber, Set<Role> roles) {
    SystemUser systemUser = userSvc.registerNewUser(email, password, firstName, lastName, roles,CurrentTimeCalendars.now());
    ShodroneUser shodroneUser = ShodroneUserFactory.makeUser(systemUser, phoneNumber);
    return userRepository.save(shodroneUser);
  }
}
````

**ShodroneUserFactory:**

```java
public class ShodroneUserFactory {
    
  public static ShodroneUser makeUser(SystemUser systemUser, String phoneNumber) {
    PhoneNumber number = PhoneNumber.valueOf(phoneNumber);
    return new ShodroneUser(systemUser, number);
  }
}
````

**ShodroneUser:**

```java
@Entity
@Table(
        name = "T_SHODRONEUSER"
)
public class ShodroneUser implements AggregateRoot<Long> {
    
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  
  @Embedded
  private PhoneNumber phoneNumber;
  
  @OneToOne(optional = false)
  private SystemUser systemUser;

  @Version
  private Long version;
  
  public ShodroneUser(final SystemUser systemUser, final PhoneNumber phoneNumber) {
    Preconditions.noneNull(systemUser, phoneNumber);
    this.systemUser = systemUser;
    this.phoneNumber = phoneNumber;
  }

  protected ShodroneUser() {
    // for ORM only
  }

  public boolean hasPhoneNumber(String phoneNumber) {
    return phoneNumber != null && this.phoneNumber.toString().equals(phoneNumber);
  }

  public boolean hasPhoneNumber(PhoneNumber phoneNumber) {
    return this.phoneNumber.equals(phoneNumber);
  }

  public boolean isSystemUser(SystemUser systemUser) {
    return this.systemUser.equals(systemUser);
  }

  @Override
  public boolean sameAs(Object other) {
    if (!(other instanceof ShodroneUser)) return false;
    return this.systemUser.equals(((ShodroneUser) other).systemUser);
  }
  
  @Override
  public Long identity() {
    return this.id;
  }
}
````

### Main Commits:

> **30/04/2025 17:44** feat: Implemented registration for backoffice users
>
> Developed the application and presentation layers to support the registration of backoffice users.

> **05/05/2025 13:26** feat: Added the ShodroneUser domain entity
> 
> Defined the core domain entities related to the Shodrone user.
> 
>  - Created the `PhoneNumber` value object, used within `ShodroneUser`.
>  - Added the `ShodroneUser` entity in the domain layer.
>  - Refactored the `Representative` entity to use `ShodroneUser` instead of `SystemUser`.

> **05/05/2025 22:03** feat: Improved the user registration system
> 
> Completed integration of the `ShodroneUser` entity into the user registration system.
> 
> - Enhanced the presentation layer for user registration.
> - Added a service for managing Shodrone users.
> - Added a factory for `ShodroneUser` instantiation.
> - Implemented a repository and persistence mechanism for `ShodroneUser`.

## 6. Integration/Demonstration

- This functionality required introducing the `ShodroneUser` entity, as the existing `SystemUser` provided by the framework did not support storing a phone number, which was a client requirement.

![Demonstration.png](demonstration.png)

## 7. Observations

None.