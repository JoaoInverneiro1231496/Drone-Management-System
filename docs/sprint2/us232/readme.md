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

The team decided to use the EAPLI framework to create a selectable menu: ListWidget and SelectWidget.

The sequence diagram below shows how the solution for this user story is intended to be implemented.

### 4.1. Realization

![Sequence Diagram](sequence%20diagram.svg)

![Sequence Diagram Select Categories](sequence%20diagram%20select%20categories.svg)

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