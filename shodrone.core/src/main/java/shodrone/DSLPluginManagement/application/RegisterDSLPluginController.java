package shodrone.DSLPluginManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.DSLPluginManagement.repositories.DSLPluginRepository;
import shodrone.DSLVersionManagement.application.DSLVersionService;
import shodrone.DSLVersionManagement.domain.DSLVersion;
import shodrone.DSLVersionManagement.repositories.DSLVersionRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.userManagement.domain.ShodroneRoles;

/**
 * Controller responsible for registering DSL plugin files associated with specific {@link DSLVersion}s.
 * <p>
 * This controller ensures proper authorization before allowing plugin registration and delegates
 * the business logic to {@link DSLVersionService} and {@link DSLPluginService}.
 * </p>
 */
public class RegisterDSLPluginController {
    private final AuthorizationService authz;
    private final DSLVersionService versionService;
    private final DSLPluginService pluginService;

    /**
     * Constructs the controller and initializes the services required for handling DSL plugin.
     */
    public RegisterDSLPluginController() {
        this.authz = AuthzRegistry.authorizationService();
        DSLVersionRepository versionRepository = PersistenceContext.repositories().dslVersions();
        DSLPluginRepository pluginRepository = PersistenceContext.repositories().dslPlugins();
        this.versionService = new DSLVersionService(versionRepository);
        this.pluginService = new DSLPluginService(pluginRepository);
    }

    /**
     * Retrieves all {@link DSLVersion}s that do not yet have an associated plugin.
     *
     * @return an iterable collection of DSL versions without registered plugins
     */
    public Iterable<DSLVersion> getVersions() {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.DRONE_TECH);

        return this.versionService.versionsWithoutPlugin();
    }

    /**
     * Registers a plugin file for a given DSL version.
     *
     * @param dslVersion the DSL version to associate the plugin with
     * @param pluginName the name of the plugin file
     * @return {@code true} if registration is successful; {@code false} otherwise
     */
    public boolean registerPlugin(DSLVersion dslVersion, String pluginName) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.DRONE_TECH);

        try {
            pluginService.registerDSLPlugin(dslVersion, pluginName);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
