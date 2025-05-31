# US 316 - Send Show Proposal to the Customer

## 1. Context

*This User Story should be developed and completed in Sprint 3.*

*The task aims to allow the CRM Collaborator to send a finalized show proposal to the customer, including all relevant details and a video preview, using a pre-defined template and system-supported format.*

## 2. Requirements

**US316** - As CRM Collaborator, I want to send the show proposal to the customer.

The proposal to be sent is a properly formatted document with the show details and a link to the video preview. 
The format of the proposal must be one supported by the system and has to be generated using the correct plugin.*

No proposal can be sent to the customer without prior successful testing of its show.**

**This is implemented in US318/347*

***This is implemented in US376*

The document must be sent to the customer representative through the costumer application.

The proposal must include:

* Show details (drone models, number, selected figures, schedule)
  * This is implemented in US310/311/312
* A link to the video simulation preview
  * This is implemented in US315
* Must be in a supported format using the configured template plugin
  * This is implemented in US318/347
  
**Acceptance Criteria:**

- US316.1. The show proposal is sent to the representative of the customer.
- US316.2. The show proposal has to be already tested (simulation) to be sent.

**Dependencies/References:**

- This user story depends on **US 310 - Create Show Proposal**, since the proposal has to exist before we can send it.
- This user story depends on **US 311 - Add Drones to a Proposal**, since the proposal needs to have the drone models and quantities.
- This user story depends on **US 312 - Add Figures to a Proposal**, since we have to include the figures the Customer asked for and the CRM Collaborator selected.
- This user story depends on **US 315 - Add Video of Simulation to the Proposal**, since the proposal includes a link to a preview video.
- This user story depends on **US 318 - Templates for Show Proposals**, as there needs to exist templates in the system to select one.
- This user story depends on **US 347 - Proposal Generation**, as there needs to exist a function that creates the text (.txt) document to be sent.
- This user story depends on **US 376 - Show Testing**, since the show proposal needs to be tested before sent.

## 3. Analysis

*To support this functionality, the team analyzed the process of generating and sending
show proposals. The proposal content must be dynamically generated from the existing show
proposal and formatted using a predefined template (validated with a plugin).*

### Relevant Domain Model Excerpts

**Show Proposal Aggregate**

![Domain Model Excerpt](domain%20model%20excerpt.svg)


## 4. Design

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