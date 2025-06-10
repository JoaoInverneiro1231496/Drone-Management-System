# US 311 - Add drones to a proposal

## 1. Context

*The task aims to allow the CRM Collaborator to define which drones are to be used in a show proposal*


## 2. Requirements

"**US311** As a CRM Collaborator, I want to configure the list of drone models (number of drones and model) of a show proposal."

> **Question:** Uma maneira de configurar a lista de drones num proposal seria, por exemplo, pedir ao utilizador o modelo do drone e em seguida pedir o número de drones para esse mesmo modelo, continuando assim para todos os modelos que ele quiser. Acha correto?
>
> > **Answer:** Pode ser. Tenha em atenção que "the number of drones of a given type in a proposal cannot exceed the total number of active drones of that type in the inventory."

> **Question:** Queria confirmar algo, para não estar a assumir erradamente, sobre uma relação entre a US310 e a US311.
Na US310, é referido que um número total de drones será incluído no show proposal, e que todas as figuras irão utilizar esses drones. Assim, ao configurar a lista de modelos de drones num show proposal, devo ter em atenção que a soma do número de drones de cada modelo não deve ultrapassar o número total de drones associado ao show proposal, correto?
>
> > **Answer:** Claro...

> **Question:** Nesta funcionalidade também é possível remover drone models do proposal?
>
> > **Answer:** Não tenho nada contra poder remover modelos de drones durante a US311. Mas note que mexer na proposta tem de eliminar o teste e aprovação/validação.
Também não pode ser possível, de forma alguma, mexer numa proposta que já foi enviada ao cliente.

> **Question:** Na elaboração da análise de requisitos para a US supra identificada, o grupo 64 identificou uma dúvida sobre a possibilidade do colaborador encarregue do show proposal, ter a possibilidade de atualizar esse mesmo, mesmo após ter sido enviado.
> No contexto em específico, é possível, adicionar ou remover modelos de drones ao show proposal, mesmo esse já ter sido enviado ao representante do cliente?
Se possível, existe alguma restrição dessa aprovação (e.x. Se o cliente já tiver aprovado o show proposal, então essa proposta já não será editável)?
>
> > **Answer:** " ter a possibilidade de atualizar esse mesmo, mesmo após ter sido enviado."
E como chegaram a essa brilhante conclusão?


**Acceptance Criteria:**

- US311.1. The system should allow the CRM Collaborator to select a drone model from the existing Shodrone drone inventory.

- US311.2. The system should allow the CRM Collaborator to specify the number of drones for the selected model.

- US311.3. The system should validate the that the selected drone model exists in the inventory.

- US311.4. The selected drone model and quantity must be stored as part of the corresponding show proposal

**Dependencies/References:**

- This user story depends on **US 310 - Create a Show Proposal**, as there needs to exist a Show Proposal in the system in order to add drones to it.

## 3. Analysis

*To support this new functionality described in the User Story, the team analysed how the drones are supposed to work in a show and how they could be selected to be in a proposal. Based on the current domain model we can present the most important parts and the general functionality of the system.*

### Relevant Domain Model Excerpts

**Drone Aggregate**

![Domain Model Excerpt 1](domain%20model%20excerpt1.svg)

**Drone Model Aggregate**

![Domain Model Excerpt 2](domain%20model%20excerpt2.svg)

**Show Proposal Aggregate**

![Domain Model Excerpt 3](domain%20model%20excerpt3.svg)

### System Sequence Diagram

![System Sequence Diagram](system%20sequence%20diagram.svg)


## 4. Design

*This section outlines the realization of the functionality, including the sequence diagram, the class diagram, design patterns used and the main tests designed to validate the implementation.*

### 4.1. Realization

![Sequence Diagram](sequence%20diagram.svg)

### 4.2. Class Diagram

![a class diagram](class%20diagram.svg "A Class Diagram")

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