package shodrone.customer.app.server.application;

import eapli.framework.infrastructure.authz.application.AuthenticationService;
import eapli.framework.infrastructure.authz.application.Authenticator;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.Role;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.userManagement.domain.PasswordHasher;
import shodrone.userManagement.domain.ShodronePasswordPolicy;
import shodrone.userManagement.domain.ShodroneRoles;

public class CustomerAppLoginController {

    private final AuthenticationService authenticator;

    /**
     * Constructs a new {@code CustomerAppLoginController} and initializes its dependencies
     * from the {@code PersistenceContext} and {@code AuthzRegistry}.
     */
    public CustomerAppLoginController() {
        this.authenticator = AuthzRegistry.authenticationService();
    }

    /**
     * Retrieves true or false depending on customer successfully login.
     * <p>
     * This method enforces that the user has one of the allowed roles and then fetches
     * the proposals linked to the customer's identity.
     * </p>
     *
     * @return true if the login was successfully and it's a customer, false otherwise
     */
    public boolean customerLoggedIn(String email, String password) {
        return authenticator.authenticate(email, password, ShodroneRoles.CUSTOMER).isPresent();

    }
}


