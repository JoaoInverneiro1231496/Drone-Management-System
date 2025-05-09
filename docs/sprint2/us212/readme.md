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

**Test 1:** Verifies that the `FilterUsersService` returns the correct users.

````java
@Test
void filterBackofficeUsersShouldReturnOnlyUsersWithoutCustomerRole() {
    SystemUser user1 = getDummyUser("admin@example.com", ShodroneRoles.ADMIN);
    SystemUser user2 = getDummyUser("customer@example.com", ShodroneRoles.CUSTOMER);
    SystemUser user3 = getDummyUser("collaborator@example.com", ShodroneRoles.CRM_COLLABORATOR);
    SystemUser user4 = getDummyUser("customerCollaborator@example.com", ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CUSTOMER);

    List<SystemUser> input = List.of(user1, user2, user3, user4);
    List<SystemUser> result = FilterUsersService.filterBackofficeUsers(input);

    assertEquals(2, result.size());
    assertTrue(result.contains(user1));
    assertTrue(result.contains(user3));
    assertFalse(result.contains(user2));
    assertFalse(result.contains(user4));
}
````

## 5. Implementation

**UpdateUserStatusController:**

```java
public class UpdateUserStatusController {
    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final UserManagementService userSvc = AuthzRegistry.userService();

    public List<SystemUser> activeUsers(){
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        // Get the backoffice active users
        return FilterUsersService.filterBackofficeUsers(userSvc.activeUsers());
    }

    public List<SystemUser> deactivatedUsers(){
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        // Get the backoffice deactivated users
        return FilterUsersService.filterBackofficeUsers(userSvc.deactivatedUsers());
    }

    public boolean activateUser(SystemUser user){
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        // Activate the user
        try {
            userSvc.activateUser(user);
            return true;
        }catch (Exception e){
            return false;
        }
    }
    
    public boolean deactivateUser(SystemUser user){
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        // Deactivate the user
        try {
            userSvc.deactivateUser(user);
            return true;
        }catch (Exception e){
            return false;
        }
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

> **30/04/2025 22:24** feat: Implemented the activation and deactivation of backoffice users
> 
> Developed the application and presentation layers to support activating and deactivating backoffice users.
> 
> - Introduced `FilterUserService` to distinguish backoffice users from customer users.
> - Added the necessary UI components and controller.

> **30/04/2025 23:12** feat: Changed return type of user filtering service
> 
> Changed the return type of the backoffice user filtering method from `Iterable<SystemUser>` to `List<SystemUser>` for improved usability.

## 6. Integration/Demonstration

- Implemented `FilterUserService` to distinguish backoffice users from customer users and enable the use of the framework's `UserManagementService` for retrieving active and disabled users.

![Demonstration-1.png](demonstration-1.png)
![Demonstration-2.png](demonstration-2.png)

## 7. Observations

None.