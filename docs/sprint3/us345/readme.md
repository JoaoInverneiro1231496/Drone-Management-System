# US 345 - Drone Language Plugin

## 1. Context

The objective of this User Story is to enable the addition of an available Figure to a Show Proposal.

This user story will be fully documented and implemented within the duration of the 3rd Sprint of the Integrative Project.


## 2. Requirements

> **US 345** - As a Drone Tech, I want to deploy and configure a plugin to be used by the system to analyse/validate a drone program.

### Specifications:

> * There must be a plugin for each different drone language.

**Client Specifications:**

> No client specifications.

**Acceptance Criteria:**

- US345.1 - ...

**Dependencies/References:**

- This user story depends on **US 344 - Generation of a drone program**, as the generation of a drone program is necessary to trigger the validation.

## 3. Analysis

*To support this new functionality described in the User Story, the team analysed how the drones are supposed to work in a show and how they could be selected to be in a proposal. Based on the current domain model we can present the most important parts and the general functionality of the system.*

### Relevant Domain Model Excerpts

**Figure Aggregate**

![Domain Model Excerpt 1](domain%20model%20excerpt1.svg)

**Show Proposal Aggregate**

![Domain Model Excerpt 2](domain%20model%20excerpt2.svg)

### System Sequence Diagram

![System Sequence Diagram](system%20sequence%20diagram.svg)


## 4. Design

*This section outlines the realization of the functionality, including the sequence diagram, the class diagram, design patterns used and the main tests designed to validate the implementation.*

### 4.1. Realization

![Sequence Diagram](sequence%20diagram.svg)

### 4.2. Class Diagram

![a class diagram](class%20diagram.svg "A Class Diagram")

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