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

  - Code

  - Name

  - Description

  - Keywords

  - Categories

- US231.3 - The catalog doesn't show decommission figures.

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

The team decided to use the EAPLI framework to create a selectable menu: ListWidget and SelectWidget.

The sequence diagram below shows how the solution for this user story is intended to be implemented.

### 4.1. Realization

![Sequence Diagram](sequence%20diagram.svg)

### 4.2. Class Diagram

![a class diagram](class%20diagram.svg)

### 4.3. Applied Patterns

- Aggregate
- Entity
- Value Object
- Service
- MVC
- Layered Architecture
- Factory

### 4.4. Acceptance Tests

## 5. Implementation

## 6. Integration/Demonstration

## 7. Observations