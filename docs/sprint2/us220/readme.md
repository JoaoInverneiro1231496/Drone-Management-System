# US 220 - Register customer

## 1. Context

The client has requested the implementation of a customer registration feature, similar to US211 (User Registration). 
This functionality must support both manual registration and a bootstrap-based setup process. 
Additionally, the system should automatically register a customer representative during the customer creation process.

## 2. Requirements

"**US220** As a CRM Collaborator, I want to register a customer, and that the system automatically creates a costumer representative for that customer."

- Implement a customer registration system that supports both manual and automated (bootstrap) creation methods.
- Extend the registration interface from **US211** to automatically create a customer representative using the details provided during customer registration.

**Client Specifications:**

> **Question:** Pode esclarecer melhor o que seria o sistema criar automaticamente um represente para o costumer? Um represente com dados fictios que posteriormente será alterado?
> 
> > **Answer:** Na UI que implementar para criar um customer terá também de pedir os dados do representante.

> **Question:** Ao registar um customer, é para colocá-lo com o estado de Created, ou damos ao utilizador a opção de escolher exibindo todos os possiveis visto não haver nenhuma us que permite a sua alteração.
>
> > **Answer:** Quanto aos estados para um novo cliente, ninguém cria um novo cliente nos estados "deleted" ou "infringement". Não faz sentido. Portanto, terá mesmo de ser "created".
Quanto ao tipo de cliente, i.e. "Regular" ou "VIP", pode ser uma escolha de quem está a criar o cliente. Mas se criarem como "regular" também não há qualquer problema.

**Acceptance Criteria:**

- **US220.1** The password requirements must comply with **US211.4** and any additional constraints defined in **US211.5**.
- **US220.2** A customer representative must be automatically created and persisted in the system when a customer is registered.
- **US220.3** A newly registered customer must be assigned the status "Created" by default.
- **US220.4** The UI must require input for the representative's information during customer registration.

**Dependencies/References:**

- This user story builds upon **US 211 - Register users**, as it reuses the mechanisms for registering customer representatives.
- The bootstrap process for creating both customers and their representatives must be included to support automated initialization.

## 3. Analysis

The team decided to allow the CRM Collaborator to select the customer type, either "Regular" or "VIP", during the registration process.

### Relevant Domain Model Excerpts

**User Aggregate:** User creation

![Domain Model Excerpt 1](domain%20model%20excerpt1.svg)

**Costumer Aggregate:** Costumer and Costumer Representative creation

![Domain Model Excerpt 2](domain%20model%20excerpt2.svg)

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