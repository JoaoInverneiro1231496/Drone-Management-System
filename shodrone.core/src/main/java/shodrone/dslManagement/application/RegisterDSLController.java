package shodrone.dslManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.dslManagement.repositories.DSLVersionRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.userManagement.domain.ShodroneRoles;

/**
 * Controller responsible for registering a new DSL version along with its plugin.
 * Ensures proper authorization before performing the registration.
 */
public class RegisterDSLController {
    private final AuthorizationService authz;
    private final DSLVersionService versionService;

    /**
     * Constructs a new {@code RegisterDSLController}, initializing the authorization
     * service and DSL version service with the appropriate repositories.
     */
    public RegisterDSLController() {
        this.authz = AuthzRegistry.authorizationService();
        DSLVersionRepository versionRepository = PersistenceContext.repositories().dslVersions();
        this.versionService = new DSLVersionService(versionRepository);
    }

    /**
     * Registers a new DSL version and its corresponding plugin file.
     *
     * @param version the DSL version string (e.g., "1.0.0")
     * @param plugin the plugin file name (must end with ".g4")
     * @return {@code true} if the DSL version and plugin were successfully registered,
     *         {@code false} if validation failed or an error occurred
     */
    public boolean registerDSL(String version, String plugin) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.DRONE_TECH);

        try {
            versionService.registerDSL(version, plugin);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
