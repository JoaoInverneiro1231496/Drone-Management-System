# US 213 - List users

## 1. Context

The client has requested a feature that allows administrators to view a list of all registered backoffice users, along with their relevant information and current status.

## 2. Requirements

"**US213** As Administrator, I want to be able to list the users of the backoffice, including their status."

- Develop a feature that displays a list of all registered backoffice users.
- Implement pagination to improve usability and reduce memory usage when handling a large number of users.

**Client Specifications:**

- None provided.

**Acceptance Criteria:**

- **US213.1** The user list must be paginated to ensure that the system does not load all user data into memory at once.
- **US213.2** Each user entry must display the name, email, roles, and current status.

**Dependencies/References:**

- This user story depends on **US 211 - Register users**, as users must first exist in the system in order to be listed.

## 3. Analysis

The team prioritized performance and scalability in designing the listing feature. Pagination was implemented at the data source level to avoid loading all users into memory. 
The team agreed on a concise set of user data fields (name, email, roles, and status).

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