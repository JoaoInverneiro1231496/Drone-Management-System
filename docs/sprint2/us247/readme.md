# US 247 - List figure categories

## 1. Context

The objective of this User Story is to list all the Figure Categories found in the Figure Category Catalogue, regardless of their active/inactive status.
This specific catalogue is a repository containing all figure categories that are registered in the system.

This user story will be fully documented and implemented within the duration of the 2nd Sprint of the Integrative Project.

## 2. Requirements

> **US 247** - As a Show Designer or as a CRM Collaborator, I want to list all figure categories in the catalogue.

### Specifications:

> * The category name, description, status information and creation date should be provided.

**Client Specifications:**

> **Question:** "É necessário, na listagem das categorias, aparecer também a data de criação e a data da última edição da cada uma das categorias ou apenas o nome, a descrição e o status?"
>
> > **Answer:** "A data de criação também pode ser útil."

**Acceptance Criteria:**

- US247.1 - All information except for the "Date of Alteration" should be displayed.

**Dependencies/References:**

"US245 - Add Figure Category" - this feature is required for there to be existing Figure Categories to be listed.

## 3. Analysis

This feature enables the listing of all existing Figure Categories.
The name, description, status information and creation date of each Figure Category should be provided, as is shown in this excerpt of the Domain Model:

**Figure Category Aggregate**

![Domain Model](domain%20model%20excerpt.svg)

## 4. Design

### 4.1. Realization

![Sequence Diagram](sequence%20diagram.svg)

### 4.2 Class Diagram

![Class Diagram](class%20diagram.svg)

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