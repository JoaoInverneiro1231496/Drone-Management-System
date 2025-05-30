# US 315 - Add video of simulation to the proposal

## 1. Context

The client has requested the addition of a feature that allows a simulation video to be linked to a show proposal.

## 2. Requirements

"**US315** As CRM Collaborator, I want to add a video of the simulated show so the customer can have a preview of the show."

- Implement the ability to attach a valid video link representing the simulation of the show to a proposal.

**Client Specifications:**

> **Question:** Para confirmar, será efetivamente um ficheiro de vídeo, ou é suficiente um link para um vídeo?
>
> > **Answer:** É um link...

**Acceptance Criteria:**

- **US315.1** The simulation video link can only be added to show proposals with the status "Open" or "Tested".
- **US315.2** The simulation video link can only be added once.

**Dependencies/References:**

- This user story depends on **US 210 - Authentication and authorization**, as the CRM collaborator must be authenticated and authorized  to add the video link.
- This user story depends on **US 310 - Create Show Proposal**, since a show proposal must exist in the system to add the video link to.

## 3. Analysis

The team decided to locate show proposals by first selecting the customer, which will narrow down the list of proposals.
It was also decided to only display the show proposals without a video link.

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