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
- **US210.2** Backoffice users must authenticate using a valid Shodrone email address (i.e., ending in @shodrone.com).
- **US210.3** Backoffice users that are disabled should not have access to the application.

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

### 4.4. Acceptance Tests

Include here the main tests used to validate the functionality. Focus on how they relate to the acceptance criteria. May be automated or manual tests.

**Test 1:** *Verifies that it is not possible to ...*

**Refers to Acceptance Criteria:** US101.1


```
@Test(expected = IllegalArgumentException.class)
public void ensureXxxxYyyy() {
	...
}
````

## 5. Implementation

*In this section the team should present, if necessary, some evidencies that the implementation is according to the design. It should also describe and explain other important artifacts necessary to fully understand the implementation like, for instance, configuration files.*

*It is also a best practice to include a listing (with a brief summary) of the major commits regarding this requirement.*

## 6. Integration/Demonstration

*In this section the team should describe the efforts realized in order to integrate this functionality with the other parts/components of the system*

*It is also important to explain any scripts or instructions required to execute an demonstrate this functionality*

## 7. Observations

*This section should be used to include any content that does not fit any of the previous sections.*

*The team should present here, for instance, a critical prespective on the developed work including the analysis of alternative solutioons or related works*

*The team should include in this section statements/references regarding third party works that were used in the development this work.*