package shodrone.showProposalPlugin.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.exceptions.UnauthenticatedException;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showProposalPlugin.repositories.ShowProposalPluginRepository;
import shodrone.userManagement.domain.ShodroneRoles;

import java.io.IOException;

public class RegisterShowProposalPluginController {

    private final AuthorizationService authz;
    private final ShowProposalPluginService showProposalPluginService;

    /**
     * Constructs the controller with required dependencies from the persistence and
     * authorization contexts.
     */
    public RegisterShowProposalPluginController() {
        ShowProposalPluginRepository pluginRepository = PersistenceContext.repositories().showProposalPlugins();
        authz = AuthzRegistry.authorizationService();
        showProposalPluginService = new ShowProposalPluginService(pluginRepository);
    }

    /**
     * Attempts to register a new show proposal plugin in the system.
     *
     * @param pluginName the name of the plugin (must be valid)
     * @param fileName     the associated file name (must end with .g4)
     * @return {@code true} if registration was successful, {@code false} otherwise
     * @throws UnauthenticatedException if the authenticated user does not have the necessary permissions.
     */
    public boolean registerPlugin(String pluginName, String fileName){
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_MANAGER);

        try {
            showProposalPluginService.registerPlugin(pluginName, fileName);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

}
