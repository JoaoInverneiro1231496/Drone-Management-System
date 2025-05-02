# US 245 - Add Figure Category

## 1. Context

The objective of this User Story is to create and add a figure category to the Figure Category Catalogue.
This specific catalogue is a repository containing all figure categories that were previously registered in the system. 
These categories will be used in other User Stories with the purpose of organising and distinguishing the figures registered in the figure catalogue.

This user story will be fully documented and implemented within the duration of the 2nd Sprint of the Integrative Project.

## 2. Requirements

> **US 245** - As a Show Designer, I want to add a figure category to the figure category catalogue.

### Specifications:

> * The category name must be unique (not case-sensitive).
>
> 
> * All Figure Categories are defined by a unique name, a description, a status, a date of creation and a date of the previous alteration.
>
> 
> * A Figure Category is created by the Show Designer by providing a name and a description. 
> The status be automatically set to active and the date of creation will be automatically registered by the system.
> The date of previous alteration is only filled in when a category's status is altered. 

**Client Specifications:**

> **Question:** "Em relação às categorias no sistema, gostava de confirmar que tipo de informação considera importante guardar no momento da sua criação. 
> Um nome, uma descrição e um status são suficientes? Se não, então que dados considera importantes guardar?"
>
> > **Answer:** "Um nome, uma descrição e um status são necessários. Quando se activa/desactiva qualquer coisa convém guardar a data da alteração.  
> Isso permite fazer pesquisas no passado com os estados válidos à data. Por isso guardar pelo menos a data de criação e a última alteração de estado parece-me essencial."

**Acceptance Criteria:**

- US245.1 - The Figure Category name cannot have any special characters except for "," and "-" as well as accent marks.
- US245.2 – When created, the Figure Category status is set to "Active", allowing it to be attributed to the figures registered in the system.

**Dependencies/References:**

No dependencies.

## 3. Analysis

This task enables the creation/registration of new Figure Categories.
In order to be created, a Figure Category requires certain information, which can be identified in this excerpt of the domain model:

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