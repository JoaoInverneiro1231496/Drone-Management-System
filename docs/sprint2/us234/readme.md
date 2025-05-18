# US 234 - Decommission Figure

## 1. Context

This User Story should be developed and completed in Sprint 2.

This feature allows the CRM Manager to decommission a Figure from the public catalog.
Once decommissioned, the Figure will no longer appear in the catalog and cannot be
selected for use in further shows.

## 2. Requirements

"**US 234** - As CRM Manager, I want to decommission a figure from the catalogue so that it will not be used anymore."

A figure is shown in the public catalog if it is marked as "Public" and has not been decommissioned (status: Active).
When a figure is decommissioned, its status changes to "Decommissioned", and it will no longer appear in the public catalog.

Only the Figures in the public catalog can turn "Decommissioned".

**Client Specifications:**

- None provided.

**Acceptance Criteria:**

- US231.1 - Only "Active" Figures can have their status change to "Decommissioned".
- US231.2 - Since the Figure is decommissioned from the catalog, it has to be "Public" (exclusivity status) as well.

**Dependencies/References:**

"US231 - Figure Catalogue" - this feature is to remove a figure from the catalog created on US231.

## 3. Analysis

This feature supports show proposal generation by giving CRM Collaborators a selectable catalog showing figure's information.

**Figure Aggregate**

![Domain Model](domain%20model.svg)

### System Sequence Diagram

![System Sequence Diagram](system%20sequence%20diagram.svg)

## 4. Design

*In this sections, the team should present the solution design that was adopted to solve the requirement. This should include, at least, a diagram of the realization of the functionality (e.g., sequence diagram), a class diagram (presenting the classes that support the functionality), the identification and rational behind the applied design patterns and the specification of the main tests used to validade the functionality.*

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

**Test 1:** *Verifies that calling decommission() changes the figure's status to DECOMMISSIONED*

```java
@Test
void decommissionShouldChangeStatus() {
    Figure figure = new Figure(name, description, exclusivityStatusPublic, keywords, customer, showDesigner);
    figure.decommission();

    assertEquals(FigureStatus.DECOMMISSIONED, figure.status());
}
```

## 5. Implementation

## 6. Integration/Demonstration

## 7. Observations
