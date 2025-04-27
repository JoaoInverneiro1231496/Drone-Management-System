# US 231 - Figure catalogue

## 1. Context

This User Story should be developed and completed in Sprint 2.

It aims to display a list of figures to be searched by the CRM Collaborator so that they can choose them while creating a show proposal.

This list aims to help the CRM Collaborator reuse figures in different proposals without requesting new ones,
as well as, implemented on US232, search for specific requests using keywords defined when each figure was created.

## 2. Requirements

"**US 231** - As CRM Collaborator, I want to list all public figures in the catalogue so that I can select them during a show proposal."

These figures belong to a public catalog, which means they can be used in any show, requested by any customer.
Those that have been created to fulfill a private request from a customer and are intended to be exclusive to that customer will be private and cannot be accessed through this catalog.
The figures presented in this catalog are already designed, tested, and stored in the system. Decommission figures shouldn't appear on this list to be selected.

**Client Specifications:**

- None provided.

**Acceptance Criteria:**

- US231.1 - The catalog only shows public figures (figures that aren't exclusive for any customer).

- US231.2 - The catalog shows, for each figure:

  - Figure Code

  -  Name

  - Description

  - Type: Static/Dynamic

  - Number of drones **(???????)**

  - Designer name **(???????)**

  - Keywords

  - Category Name

- US231.3 - The catalog doesn't show decommission figures.

- US231.4 - Pagination should be supported for a large sets of figures.

**Dependencies/References:**

"US232 - Search Figure catalogue" - US232 needs this US to be concluded since US232 is a search functionality to be included in this catalog.

"US233 - Add Figure to the catalogue" - the catalog should show the figures added to it on US233.

"US234 - Decommission Figure" - the catalog won't show decommissioned figures, figures are decommissioned with a functionality implemented on US234.

## 3. Analysis

This feature supports show proposal generation by giving CRM Collaborators a selectable catalog showing figure's information.

### Figure Aggregate - Domain Model Excerpt

![Domain Model](domain%20model.svg)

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