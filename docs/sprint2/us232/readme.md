# US 232 - Search Figure catalogue

## 1. Context

This User Story should be developed and completed in Sprint 2.

This search feature is applied to a figure catalog, helping the CRM Collaborator 
avoid browsing through a large number of figures by allowing searches based on specific 
categories and keywords defined when each figure was created.

## 2. Requirements

"**US 232** - As CRM Collaborator, I want to search the figure catalogue by category and/or keyword. The search should ignore accents and shouldn’t be case sensitive"

The filters used in this search feature are two: category or keywords.

Each figure has a category to help identify it (e.g., birthday, wedding, corporate logo, national holiday, concert, etc.),
and each category belongs to a specific category catalog within the system, being restricted to the predefined categories available in it.

Keywords are defined when the figure is created, with no restrictions except for special characters.
When searching by a keyword, the search shouldn't be case and accent marks sensitive.


**Client Specifications:**
> **Question:** Podemos considerar que o conceito "Category" existem em um "catalogo", podendo assim ser selecionadas?
>
> > **Answer:** Sim

> **Question:** No que toca a "Keyword", estas podem ser livres, ou seja, é um valor introduzido pelo utilizador?
>
> > **Answer:** Sim. A comparação não deve ser case sensitive e deve ignorar acentos.

**Acceptance Criteria:**

- US232.1 - The catalog only shows figures according to the Acceptance Criteria defined for US231.
- US232.2 - The category used to search should already exist in the system as a category.
- US232.3 - The keyword search is case-insensitive and accent-insensitive.

**Dependencies/References:**

"US231 - Figure Catalogue" - this search feature is applied to the figure catalog created on US231.

## 3. Analysis

This feature supports show proposal generation by giving CRM Collaborators a selectable catalog with a search feature by category or keywords.

**Figure Aggregate**

![Domain Model](domain%20model.svg)

### System Sequence Diagram

![System Sequence Diagram](system%20sequence%20diagram.svg)

## 4. Design

*In this sections, the team should present the solution design that was adopted to solve the requirement. This should include, at least, a diagram of the realization of the functionality (e.g., sequence diagram), a class diagram (presenting the classes that support the functionality), the identification and rational behind the applied design patterns and the specification of the main tests used to validade the functionality.*

The team decided to use the EAPLI framework to create a selectable menu: ListWidget and SelectWidget.

The sequence diagram below shows how the solution for this user story is intended to be implemented.

### 4.1. Realization

![Sequence Diagram](sequence%20diagram.svg)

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