# US 230 - Show Request


## 1. Context

*This feature represents one of the core functionalities for the Shodrone system as it initiates the business
process of planning and producing costumized drone shows for costumers.*

## 2. Requirements

"**US230** As a CRM Collaborator, I want to register a show request."

**Client Specifications:**
> **Question:** Um cliente pode pedir dois show requests na mesma data e hora? Se sim, podem também ser na mesma geolocalização?
> 
> > **Answer:** Não há nada nos requisitos que o impeça.

> **Question:** Existe algum atributo do show request que o identifique unicamente no negócio?
>
> > **Answer:** Cada show request terá provavelmente um número ou um código. Uma prática usual é numerar sequencialmente os show requests dentro do mesmo ano (e.g. 22/2025).

> **Question:** Tendo em conta que o Show request terá que ter informação acerca da localização do espetáculo, o cliente deseja implementar regras de negócio para este campo?
> Por exemplo:
> - existem zonas de exclusão aérea, onde não é permitido tráfego aéreo
> - existem zonas onde não são permitidos drones.
>
> > **Answer:** O local terá uma localização, incluindo altitude, porque esta última pode afetar o funcionamento dos drone. Nada mais.

> **Question:** Como é que os show requests são identificados no sistema, ou seja, quando se pesquisa por um show request por exemplo, pesquisa-se pelo cliente ou outra coisa?
>
> > **Answer:** Seria interessante conseguir pesquisar por cliente e/ou intervalo de datas e/ou CRM Colaborator. Ou seja, qualquer combinação dos três.

> **Question:** Podemos considerar que o "status", quer do "show request" quer do "show proposal", tem valores definidos, podendo ser selecionados, ou que é introduzido pelo utilizador? Se forem valores definidos, os seguintes podem ser utilizados? Valores para "show proposal": "Accepted", "Waiting for response", "Rejected"; Valores para "show request": "Accepted"(Foi aceite pelo "CRM Collaborator" e o proposal irá ser pensado e enviado), "Rejected"(O request não será realizado).
>
> > **Answer:** O que pode fazer sentido num show request? É criado duma vez (num estado válido) ou de forma incremental? Talvez seja mais fácil considerar que é criado duma vez.
> É dito nos requisitos que muda de estado quando há uma proposta aceite.
> Não é dito mais nada.

> **Question:** Na seção 3.1.4 "Show Request" do enunciado, é mencionado que um pedido de espetáculo inclui um "Time" ("A show request includes the customer, place, Time..."). Gostaria de esclarecer se este "Time" refere-se apenas a um horário específico ou se inclui também uma data. Poderia esclarecer esse ponto?
>
> > **Answer:** É de esperar que o cliente indique ao CRM Collaborator uma data e uma hora/instante para o show.

**Acceptance Criteria:**

- US230.1 The system must allow the CRM Collaborator to input and save show request details including:
    * Customer
    * Place
    * Time
    * Number of drones requested
    * Duration
    * Description document (Sequence of figure from the catalogue or request of new figures)
    * Customer's exclusivity requirements
    * Author of the request
    * History

- US230.2. If new figures are requested, the system should allow the CRM Manager to assign the request to a Show Designer.
- US230.3. The system should validate mandatory fields before allowing the submission of a show request.

**Dependencies/References:**

- This user story depends on **US 210 - Authentication and authorization**, as the collaborator needs to be registered and authenticated in the system in order to be allowed to create the show request.


## 3. Analysis

*To properly design the Show Request feature, we analyzed the full flow of how a drone show is initiated within Shodrone. The feature serves as the entry point for several downstream processes*


### Relevant Domain Model Excerpt
**Show Request Aggregate:** Show Request creation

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