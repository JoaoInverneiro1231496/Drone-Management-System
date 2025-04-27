# US 212 - Disable/enable users

## 1. Context

The client has requested a feature that allows administrators to enable or disable user accounts in the backoffice system. 
This functionality is essential for managing user access without permanently deleting their data.

## 2. Requirements

"**US212** As Administrator, I want to be able to disable/enable users of the backoffice."

- Implement functionality that allows administrators to toggle the status of a user (enabled/disabled) in the backoffice.
- When a user is disabled, they must be prevented from accessing the backoffice application.
- User data must remain intact regardless of their enabled/disabled status.

**Client Specifications:**

- None provided.

**Acceptance Criteria:**

- **US212.1** Administrators must be able to disable and re-enable users repeatedly without data loss or error.
- **US212.2** A disabled user must be unable to log in to the backoffice application, but their account details must remain stored in the system.

**Dependencies/References:**

- This user story depends on **US 211 - Register users**, as users must first exist in the system in order to be enabled or disabled.

## 3. Analysis

The team chose to prompt the administrator to specify the type of action (enabling or disabling a user), helping streamline the process of locating the appropriate users. 
Pagination was also introduced to enhance usability and performance when browsing through large user lists.

### Relevant Domain Model Excerpt

![Domain Model Excerpt](domain%20model%20excerpt.svg)

### System Sequence Diagram

![System Sequence Diagram](system%20sequence%20diagram.svg)

## 4. Design

### 4.1. Realization

![Sequence Diagram](sequence%20diagram.svg)

### 4.2. Class Diagram

![Class Diagram](class%20diagram.svg)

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