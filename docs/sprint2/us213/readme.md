# US 213 - List users

## 1. Context

The client has requested a feature that allows administrators to view a list of all registered backoffice users, along with their relevant information and current status.

## 2. Requirements

"**US213** As Administrator, I want to be able to list the users of the backoffice, including their status."

- Develop a feature that displays a list of all registered backoffice users.
- Implement pagination to improve usability and reduce memory usage when handling a large number of users.

**Client Specifications:**

- None provided.

**Acceptance Criteria:**

- **US213.1** The user list must be paginated to ensure that the system does not load all user data into memory at once.
- **US213.2** Each user entry must display the name, email, roles, and current status.

**Dependencies/References:**

- This user story depends on **US 211 - Register users**, as users must first exist in the system in order to be listed.

## 3. Analysis

The team prioritized performance and scalability in designing the listing feature. Pagination was implemented at the data source level to avoid loading all users into memory. 
The team agreed on a concise set of user data fields (name, email, roles, and status).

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

**ListUsersController:**

```java
public class ListUsersController {
    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final UserManagementService userSvc = AuthzRegistry.userService();
    
    public Iterable<SystemUser> backofficeUsers() {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        // Get all backoffice users
        return FilterUsersService.filterBackofficeUsers(userSvc.allUsers());
    }
}
````

**FilterUsersService:**

```java
public class FilterUsersService {
    
    public static List<SystemUser> filterBackofficeUsers(Iterable<SystemUser> users) {
        List<SystemUser> filteredUsers = new ArrayList<>();

        for(SystemUser user : users){
            if(!user.hasAny(ShodroneRoles.CUSTOMER)){
                filteredUsers.add(user);
            }
        }

        return filteredUsers;
    }
}
````

### Main Commits:

> **30/04/2025 23:05** feat: Implemented the backoffice user listing
> 
> Developed the application and presentation layers to display a list of backoffice users.

## 6. Integration/Demonstration

![Demonstration.png](demonstration.png)

## 7. Observations

None.