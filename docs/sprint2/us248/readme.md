# US 248 - Inactivate/Activate a figure category

## 1. Context

The objective of this User Story is to enable the inactivation/activation of existing Figure Categories, switching their status if successful.

This user story will be fully documented and implemented within the duration of the 2nd Sprint of the Integrative Project.

## 2. Requirements

> **US 247** - As a Show Designer, I want to inactivate/activate an existing figure category in the figure category catalogue.


### Specifications:

> * Inactivated categories cannot be used in new figures.
> 
> * If inactivation/activation is successful, a Figure Category's "Date of Alteration" is updated automatically.

**Client Specifications:**

> **No Client Specifications.**

**Acceptance Criteria:**

- US248.1 - New Figures cannot have inactivated categories.

**Dependencies/References:**

"US245 - Add Figure Category" - this feature is required for there to be existing Figure Categories available for inactivation/activation.

## 3. Analysis

This feature permits the inactivation/activation of Figure Categories. Consequently, altering the status information and updating the "Date of Alteration" when successful.

**Figure Category Aggregate**

![Domain Model](domain%20model%20excerpt.svg)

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