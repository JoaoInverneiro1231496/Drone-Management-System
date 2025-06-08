# US 317 - Mark show proposal as accepted

## 1. Context

*This task introduces a new functionality that allows the CRM Collaborator to
mark a show proposal as accepted after it has been previously accepted by the
customer representative. This ensures synchronization between the customer and
Backoffice applications.*

## 2. Requirements

**US 317** As CRM Collaborator, I want to mark the proposal as accepted by the customer after it has been accepted
by a Customer Representative in the Customer App.

> **Question:**
>
> > **Answer:** 

> **Question:**
>
> > **Answer:**

> **Question:**
>
> > **Answer:**

> **Question:**
>
> > **Answer:**


**Acceptance Criteria:**

- US317.1. The system should validate that only proposals in a **SENT** state can be marked as accepted.

- US317.2. The system should allow the CRM Collaborator to mark a proposal as **ACCEPTED**

**Dependencies/References:**

- This user story depends on **US310 - Create Show Proposal**, as the show proposal needs to be registered in the system in order for it to be able to be marked as accepted.
- This user story depends on **US 316 - Send show proposal to the customer**, as the show proposal needs to be sent to the customer in order to be accepted.

## 3. Analysis

*To support this new functionality described in the User Story, the team conducted an analysis of the existing
domain and application logic related to show proposals and their lifecycle.*

### Relevant Domain Model Excerpts

**Show Proposal Aggregate**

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