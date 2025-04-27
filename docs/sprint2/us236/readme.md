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