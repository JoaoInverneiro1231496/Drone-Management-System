# US 340 - DSL Plugin

## 1. Context

The client has requested a feature that enables the deployment and configuration of a plugin to analyze a figure's high-level description.

## 2. Requirements

**US340** As a Drone Tech, I want to deploy and configure a plugin to be used by the system to analyse the figure high-level description.

- Enable Drone Tech users to upload and configure a DSL plugin for system use.

**Client Specifications:**

> **Question:** Boa noite, o sistema apenas suporta um plugin para a DSL?
> 
> > **Answer:** Precisa de um plugin para cada versão da DSL

**Acceptance Criteria:**

- **US340.1** The plugin file name must conform to a valid format.
- **US340.2** Each DSL version must have an associated DSL plugin.

**Dependencies/References:**

- This user story depends on **US 210 - Authentication and authorization**, as only authenticated and authorized Drone Techs can configure the plugin.

## 3. Analysis

The team decided that when a DSL plugin is registered, its associated DSL version must also be recorded in the system.

### Relevant Domain Model Excerpt

![Domain Model Excerpt](domain%20model%20excerpt.svg)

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