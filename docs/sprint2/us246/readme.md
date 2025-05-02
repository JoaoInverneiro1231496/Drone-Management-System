# US 246 - Edit figure category

## 1. Context

The objective of this User Story is to edit an existing Figure Category from the Figure Category Catalogue.
This specific catalogue is a repository containing all figure categories that were previously registered in the system.
The Figure Categories can be edited to provide a flexible approach to organising and updating categorised Figures.

This user story will be fully documented and implemented within the duration of the 2nd Sprint of the Integrative Project.

## 2. Requirements

> **US 246** - As a Show Designer, I want to edit an existing figure category in the figure category catalogue.

### Specifications:

> * A Figure Category can have its name and description edited by the Show Designer, but the name must still be unique. In addition, the status' alteration will be tasked by another user story (US 248).
> 
> 
> * When a Figure Category is edited correctly, the "Date of Alteration" will be updated automatically.

**Client Specifications:**

> **Question:** "Em relação às categorias no sistema, gostava de confirmar que tipo de informação considera importante guardar no momento da sua criação.
> Um nome, uma descrição e um status são suficientes? Se não, então que dados considera importantes guardar?"
>
> > **Answer:** "Um nome, uma descrição e um status são necessários. Quando se activa/desactiva qualquer coisa convém guardar a data da alteração.  
> Isso permite fazer pesquisas no passado com os estados válidos à data. Por isso guardar pelo menos a data de criação e a última alteração de estado parece-me essencial."

**Acceptance Criteria:**

- US246.1 - The Figure Category name cannot have any special characters except for "," and "-" as well as accent marks.
- US233.2 - The Figure Category's "Date of Alteration" is updated whenever an edit is successful.

**Dependencies/References:**

"US245 - Add Figure Category" - this feature is required for there to be existing Figure Categories available for editing.

## 3. Analysis

This feature enables the alteration of existing Figure Categories.
In order to be edited successfully, a new unique name, a new description or both must be provided, as shown in this excerpt of the domain model:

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