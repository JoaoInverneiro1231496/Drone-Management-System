package shodrone.DSLVersionManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.DSLVersionManagement.domain.DSLVersion;
import shodrone.DSLVersionManagement.repositories.DSLVersionRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.userManagement.domain.ShodroneRoles;

/**
 * Controller responsible for handling the registration of new {@link DSLVersion} instances.
 * <p>
 * This controller ensures that only authorized users can register new DSL versions
 * and delegates the business logic to the {@link DSLVersionService}.
 * </p>
 */
public class RegisterDSLVersionController {
    private final AuthorizationService authz;
    private final DSLVersionService versionService;

    /**
     * Constructs the controller and initializes the services required for handling DSL versions.
     */
    public RegisterDSLVersionController() {
        this.authz = AuthzRegistry.authorizationService();
        DSLVersionRepository versionRepository = PersistenceContext.repositories().dslVersions();
        this.versionService = new DSLVersionService(versionRepository);
    }

    /**
     * Attempts to register a new DSL version with the given version string.
     *
     * @param version the version string in the format "x.y.z"
     * @return {@code true} if the registration succeeds; {@code false} otherwise
     */
    public boolean registerVersion(String version) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.DRONE_TECH);

        try {
            versionService.registerDSLVersion(version);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}