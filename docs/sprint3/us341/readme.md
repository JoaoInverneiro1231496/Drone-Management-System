# US 341 -  Validate Figure Description

## 1. Context

*This User Story should be developed and completed in Sprint 3.*

*The task aims to allow the Show Designer to provide a DSL (high-level description of the figure)
while registering it, this DSL is a .txt file that will be tested by a plugin already registered in the system
according to the chosen DSL Version.*

## 2. Requirements

**US318** - As a Show Designer, I want to validate the syntax of the figure description (DSL), so that I can register the figure in the system.

When registering a new figure, the show designer will have to choose a DSL Version and provide
a .txt file with the figure description itself including the Drone Type required to perform the figure. 
Choosing a DSL Version implies which plugin the system will be using to test the given .txt file format.


**Acceptance Criteria:**

- US341.1 Only the Show Designer can register a new figure.
- US341.2 There must be at least one plugin already registered in the system to proceed with the figure registration.
- US341.3 The .txt DSL file must pass plugin verification to successfully register the figure. Otherwise, the figure will not be saved.

**Dependencies/References:**

- This user story depends on **US 233 - Add Figure to the Catalogue**, the dsl will be joining the requirements 
to fulfill a figure registration.
- This user story depends on **US 340 - DSL Plugin**, since there must be at least one plug in already
registered in the system to proceed with a figure registration.

## 3. Analysis

*Templates allow consistent formatting of show proposals. These templates are validated using plugins to ensure they conform to the expected structure and syntax. Once validated and stored, they are selectable when generating proposals.*

### Relevant Domain Model Excerpts

**Show Proposal Aggregate**

![Domain Model Excerpt](domain%20model%20excerpt.svg)


## 4. Design

### 4.1. Realization

![a class diagram](class%20diagram.svg "A Class Diagram")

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