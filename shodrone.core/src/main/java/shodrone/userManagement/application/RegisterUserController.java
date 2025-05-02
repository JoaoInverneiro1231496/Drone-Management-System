package shodrone.userManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.application.exceptions.UnauthenticatedException;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.time.util.CurrentTimeCalendars;
import eapli.framework.validations.Preconditions;
import shodrone.userManagement.domain.ShodroneRoles;

import java.util.Set;

/**
 * Controller responsible for handling the logic of registering a new user
 * in the Shodrone backoffice system.
 */
public class RegisterUserController {
    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final UserManagementService userSvc = AuthzRegistry.userService();

    /**
     * Retrieves the list of role types available for backoffice users,
     * excluding customer-facing roles.
     *
     * @return an array of {@link Role} objects valid for user registration.
     */
    public Role[] getRoleTypes(){
        return ShodroneRoles.nonCostumerValues();
    }

    /**
     * Registers a new user in the system after validating permissions and domain constraints.
     *
     * @param firstName the user's first name.
     * @param lastName  the user's last name.
     * @param email     the user's email, which must belong to the Shodrone domain.
     * @param password  the user's password.
     * @param roles     a set of roles to assign to the user.
     * @return {@code true} if the user was successfully registered; {@code false} otherwise.
     * @throws IllegalArgumentException if the email does not belong to the Shodrone domain.
     * @throws UnauthenticatedException if the authenticated user does not have the necessary permissions.
     */
    public boolean registerUser(String firstName, String lastName, String email, String password, Set<Role> roles){

        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.ADMIN);

        // Ensure the email is valid for the organization's domain
        Preconditions.ensure(email.contains("@shodrone"), "The email address must belong to the Shodrone domain (i.e., end with @shodrone)");

        // Attempt to register the new system user
        SystemUser user = userSvc.registerNewUser(email, password, firstName, lastName, roles, CurrentTimeCalendars.now());

        return user != null;
    }
}
