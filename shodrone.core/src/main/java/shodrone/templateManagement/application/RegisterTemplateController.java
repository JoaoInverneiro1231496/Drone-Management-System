package shodrone.templateManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.exceptions.UnauthenticatedException;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showProposalPluginManagement.application.ShowProposalPluginService;
import shodrone.showProposalPluginManagement.domain.ShowProposalPlugin;
import shodrone.templateManagement.domain.ShowProposalTemplate;
import shodrone.showProposalPluginManagement.repositories.ShowProposalPluginRepository;
import shodrone.templateManagement.repositories.TemplateRepository;
import shodrone.userManagement.domain.ShodroneRoles;

/**
 * Controller responsible for registering new {@link ShowProposalTemplate} instances
 * in the system. Ensures proper authorization before delegating to the service layer.
 */
public class RegisterTemplateController {
    private final AuthorizationService authz;
    private final TemplateManagementService templateService;
    private final ShowProposalPluginService showProposalPluginService;

    /**
     * Constructs the controller with required dependencies from the persistence and
     * authorization contexts.
     */
    public RegisterTemplateController() {
        TemplateRepository templateRepo = PersistenceContext.repositories().templates();
        ShowProposalPluginRepository pluginRepository = PersistenceContext.repositories().showProposalPlugins();

        authz = AuthzRegistry.authorizationService();
        templateService = new TemplateManagementService(templateRepo);
        showProposalPluginService = new ShowProposalPluginService(pluginRepository);
    }

    public Iterable<ShowProposalPlugin> getPlugins(){
        return showProposalPluginService.allplugins();
    }

    /**
     * Attempts to register a new show proposal template in the system.
     *
     * @param templateName the name of the template (must be valid)
     * @param fileName     the associated file name (must end with .txt)
     * @param plugin     the associated plugin
     * @return {@code true} if registration was successful, {@code false} otherwise
     * @throws UnauthenticatedException if the authenticated user does not have the necessary permissions.
     */
    public boolean registerTemplate(String templateName, String fileName, ShowProposalPlugin plugin) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_MANAGER);

        return templateService.registerTemplate(templateName, fileName, plugin);

    }
}
