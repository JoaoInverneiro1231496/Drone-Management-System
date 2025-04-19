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
  - Include at least one special character (non-alphanumeric)
- **US211.5** The password must be hashed before being stored in the database.

**Dependencies/References:**

- This user story depends on **US 210 - Authentication and authorization**, as the administrator must be authenticated and authorized to access the registration feature.
- The bootstrap process for registering users must also be implemented as part of this requirement to facilitate automated setup.

## 3. Analysis

The registration feature was designed to support both manual user creation and bootstrap processes. 
Password strength rules were defined by the team to strike a balance between security and usability.

### Relevant Domain Model Excerpt

![Domain Model Excerpt](domain%20model%20excerpt.svg)

## 4. Design

*In this sections, the team should present the solution design that was adopted to solve the requirement. This should include, at least, a diagram of the realization of the functionality (e.g., sequence diagram), a class diagram (presenting the classes that support the functionality), the identification and rational behind the applied design patterns and the specification of the main tests used to validade the functionality.*

### 4.1. Realization

![a class diagram](class-diagram-01.svg "A Class Diagram")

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