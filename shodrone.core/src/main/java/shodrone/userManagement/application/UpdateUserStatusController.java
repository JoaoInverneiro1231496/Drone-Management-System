package shodrone.userManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.application.exceptions.UnauthenticatedException;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.userManagement.domain.ShodroneRoles;

import java.util.List;

/**
 * Controller responsible for managing the activation and deactivation
 * of users in the Shodrone backoffice system.
 */
public class UpdateUserStatusController {
    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final UserManagementService userSvc = AuthzRegistry.userService();

    /**
     * Retrieves all currently active backoffice users.
     *
     * @return a list of active {@link SystemUser} objects.
     * @throws UnauthenticatedException if the authenticated user does not have the necessary permissions.
     */
    public List<SystemUser> activeUsers(){
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        // Get the backoffice active users
        return FilterUsersService.filterBackofficeUsers(userSvc.activeUsers());
    }

    /**
     * Retrieves all currently deactivated backoffice users.
     *
     * @return a list of deactivated {@link SystemUser} objects.
     * @throws UnauthenticatedException if the authenticated user does not have the necessary permissions.
     */
    public List<SystemUser> deactivatedUsers(){
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        // Get the backoffice deactivated users
        return FilterUsersService.filterBackofficeUsers(userSvc.deactivatedUsers());
    }

    /**
     * Attempts to activate the given user.
     *
     * @param user the {@link SystemUser} to activate.
     * @return {@code true} if the user was successfully activated; {@code false} otherwise.
     * @throws UnauthenticatedException if the authenticated user does not have the necessary permissions.
     */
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

    /**
     * Attempts to deactivate the given user.
     *
     * @param user the {@link SystemUser} to deactivate.
     * @return {@code true} if the user was successfully deactivated; {@code false} otherwise.
     * @throws UnauthenticatedException if the authenticated user does not have the necessary permissions.
     */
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
