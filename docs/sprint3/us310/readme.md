# US 310 - Create Show Proposal

## 1. Context

The client has requested the development of a feature that enables the initiation of the show proposal creation process.

## 2. Requirements

"**US310** As a CRM Collaborator I want to start the process for creating a show proposal so that we can reply to the customer."

- Implement functionality that allows CRM collaborators to begin the process of creating a show proposal.
- The proposal must specify the total number of drones intended for the show. Currently, every figure in the show must utilize all available drones.
- The show proposal must follow a predefined template.

**Client Specifications:**

> **Question:**  Sempre que o CRM collaborator cria uma proposta é obrigado a escolher um template antes?
>
> > **Answer:** Acho que está claro que uma proposta é baseada numa template. Criar uma proposta sem escolher a template não faz sentido.

> **Question:** Bom dia, como é que os show proposals são identificados no sistema, ou seja, quando se pesquisa por um show proposal por exemplo, pesquisa-se pelo quê?
>
> > **Answer:** Pode-se pesquisar por muita coisa. Por exemplo, cliente, CRM Controller, figuras incluídas na proposta, data, número de drones, modelos de drones, etc.

**Acceptance Criteria:**

- **US310.1** The creation of a show proposal must be initiated from an existing show request.
- **US310.2** Each show proposal must be linked to a specific template.
- **US310.2** A newly created proposal must be assigned the status "Open" by default.

**Dependencies/References:**

- This user story depends on **US 210 - Authentication and authorization**, as the CRM collaborator must be authenticated and authorized to access the show proposal creation.
- This user story depends on **US 230 - Show Request**, since a show proposal must originate from an existing show request.
- Show proposal templates must exist in the system so that the show proposal can be associated with.

## 3. Analysis

The team agreed to prompt the user with data from the linked show request, allowing the user to modify any relevant fields as needed.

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