# US 235 - List Show Requests of Client

## 1. Context

*This task is being developed as part of the core CRM features that support customer relationship tracking and show management.*


## 2. Requirements

"**US 235** As CRM Manager or CRM Collaborator, I want to list all show requests of a client."

**Client Specifications:**

- None provided. 

**Acceptance Criteria:**

- US235.1. The show request status information should be provided. 

- US235.2. The list must be paginated or scrollable if the number of requests exceeds a set threshold.

- US235.3. The system must list all show requests associated with the selected client.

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