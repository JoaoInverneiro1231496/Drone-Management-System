# US 373 - Get show info

## 1. Context

The client has requested the implementation of a feature that allows customers to retrieve detailed information about a show, whether it is scheduled or has already occurred.

## 2. Requirements

"**US373** As a Customer, I want to get the details of a show (scheduled or in the past), including the drone models, figures, duration, etc."

- Enable customers to view comprehensive details of a show.

**Client Specifications:**

- None provided.

**Acceptance Criteria:**

- **US373.1** The system must return show details for both scheduled and past shows.
- **US373.2** Only customers with valid access should be able to retrieve this information.

**Dependencies/References:**

- This user story depends on **US 210 - Authentication and authorization**, as only authenticated and authorized customer representatives should access show information.
- This user story depends on **US 371 - Accept/reject proposal**, since a show must originate from an accepted proposal.

## 3. Analysis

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