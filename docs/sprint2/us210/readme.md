# US 210 - Authentication and authorization

## 1. Context

Shodrone requires the system to implement authentication and authorization for all users and features. 
The development team will design and develop a secure login mechanism that incorporates role-based access control.

## 2. Requirements

"**US210** As a Project Manager, I want the system to support and apply authentication and authorization for all its users and functionalities."

- Implement a secure login system that validates users using their email and password.
- Introduce role-based access control to manage user permissions across the application.

**Client Specifications:**

- None provided.

**Acceptance Criteria:**

- **US210.1** The authentication and authorization mechanism must be operational in both the backoffice and the customer application.
- **US210.2** Backoffice users that are disabled should not have access to the application.

**Dependencies/References:**

- The authentication system depends on the EAPLI framework, which provides core functionality support.

## 3. Analysis

The team analyzed the authentication requirements and decided to leverage the EAPLI framework’s built-in authentication modules to ensure consistency and security.

### Relevant Domain Model Excerpt

![Domain Model Excerpt](domain%20model%20excerpt.svg)

### System Sequence Diagram

![System Sequence Diagram](system%20sequence%20diagram.svg)

## 4. Design

Since the User Story does not specify a particular functionality, the Sequence Diagram and Class Diagram will instead illustrate the login functionality.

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

**Test 1:** Ensures that `PasswordHasher` correctly validates a raw password against its encoded version.
````java
@Test
void matchesShouldReturnTrueForValidMatch() {
    String rawPassword = "MySecurePass123";
    String encoded = hasher.encode(rawPassword);

    assertTrue(hasher.matches(rawPassword, encoded));
}
````

**Test 2:** Verifies that `PasswordHasher` can successfully identify an incorrect match.
````java
@Test
void matchesShouldReturnFalseForWrongPassword() {
    String rawPassword = "RightPassword";
    String wrongPassword = "WrongPassword";
    String encoded = hasher.encode(rawPassword);

    assertFalse(hasher.matches(wrongPassword, encoded));
}
````

**Test 3:** Verifies that `PasswordHasher` can handle null types when matching passwords.
````java
@Test
void matchesShouldReturnFalseWhenEncodedPasswordIsNull() {
    assertFalse(hasher.matches("validPassword", null));
}
````

**Test 4:** Verifies that `PasswordHasher` can handle incorrect parameters when matching passwords.
````java
@Test
void matchesShouldThrowIllegalArgumentExceptionWhenRawPasswordIsNull() {
    String encoded = hasher.encode("validPassword");
    assertThrows(IllegalArgumentException.class, () -> hasher.matches(null, encoded));
}
````

## 5. Implementation

**AuthenticationCredentialHandler:**

```java
public class AuthenticationCredentialHandler implements CredentialHandler {

    private final Authenticator authenticationService = AuthzRegistry.authenticationService();

    @Override
    public boolean authenticated(String email, String password, Role onlyWithThis) {
        return authenticationService.authenticate(email, password, onlyWithThis).isPresent();
    }

}
````

**PasswordHasher:**

```java
public final class PasswordHasher implements PasswordEncoder {

    private static final int STRENGTH = 12; // log rounds; default is 10

    private final BCryptPasswordEncoder encoder;
    
    public PasswordHasher() {
        this.encoder = new BCryptPasswordEncoder(STRENGTH);
    }
    
    @Override
    public String encode(CharSequence rawPassword) {
        return encoder.encode(rawPassword);
    }
    
    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        return encoder.matches(rawPassword, encodedPassword);
    }
}
````


### Main Commits:

> **20/04/2025 11:36** feat: Added the initial login mechanism
> 
> Implemented the base for the authentication and authorization mechanism, using eCafeteria as a base for some classes and methods.
> 
> - Added the base UI for each application (backoffice, customer app and bootstrap).
> - Added the application layer for authentication purposes.
> - Added the presentation layer for authentication purposes.

> **21/04/2025 13:00** feat: Added menus with authentication to the app
> 
> Added the main menus for the backoffice and customer app. These menus also contain the base for authorization.
> 

> **25/04/2025 15:04** feat: Updated the login to use email instead of username
> 
> Updated how the system user stores the primary key, from a username to an email.
> Changed what the login UI asks, now being the email and password.

> **25/04/2025 19:42** feat: Updated how the password is encoded
> 
> Implemented a password encoder in the system.
> 
> - Made a password hasher that manly uses BCrypt hashing algorithm.
> - Updated how a password is stored in the database, from plain text to hash.

## 6. Integration/Demonstration

![Demonstration.png](demonstration.png)

## 7. Observations

Field "Username" in SystemUser was filled with contents of the email.