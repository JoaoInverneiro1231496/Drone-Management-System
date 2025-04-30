package shodrone.userManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.application.exceptions.UnauthenticatedException;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.userManagement.domain.ShodroneRoles;

/**
 * Controller responsible for retrieving system users for listing purposes.
 * It ensures only authorized users can view the list of backoffice users.
 */
public class ListUsersController {
    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final UserManagementService userSvc = AuthzRegistry.userService();

    /**
     * Retrieves all system users excluding customers (i.e., backoffice users only).
     * Access is restricted to users with ADMIN or POWER_USER roles.
     *
     * @return an iterable of {@link SystemUser} representing backoffice users.
     * @throws UnauthenticatedException if the user lacks appropriate permissions.
     */
    public Iterable<SystemUser> backofficeUsers() {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        // Get all backoffice users
        return FilterUsersService.filterBackofficeUsers(userSvc.allUsers());
    }
}
