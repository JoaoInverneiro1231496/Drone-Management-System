# US 318 - Templates for Show Proposals

## 1. Context

*This User Story should be developed and completed in Sprint 3.*

*The task aims to allow the CRM Manager to configure templates used to format show proposals. These templates are required to ensure that the proposals sent to customers follow a predefined and professional format.*

## 2. Requirements

**US318** - As CRM Manager, I want to be able to configure the template that formats the document to be sent to
the customer. The plugin used to validate the proposal template must be previously registered in the system.

To create a Proposal Template it's needed:

- Name
- Template file (.txt)

The template file must contain the personalized information enclosed in square brackets "[ ]".

The plugin (already registered in the system) will validate the template before accepting and registering it in the system.

**Acceptance Criteria:**

- US318.1 Only the CRM Manager can register a new template to be used for proposals.
- US318.2 The system validates the template using the associated plugin before accepting it.
- US318.3 The plugin used to validate de template needs to be already registered in the system.
- US318.4 Templates must be stored and listed in the system for future use.

**Dependencies/References:**

- This user story is used on **US 316 - Send Show Proposal to the Customer**, which uses the registered template to generate the proposal.
- This user story is used on **US 347 - Proposal Generation**, which relies on templates to produce the final document.

## 3. Analysis

*Templates allow consistent formatting of show proposals. These templates are validated using plugins to ensure they conform to the expected structure and syntax. Once validated and stored, they are selectable when generating proposals.*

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