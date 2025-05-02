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