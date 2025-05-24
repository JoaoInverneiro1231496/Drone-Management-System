package shodrone.templateManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.exceptions.UnauthenticatedException;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.templateManagement.domain.ShowProposalTemplate;
import shodrone.templateManagement.repositories.TemplateRepository;
import shodrone.userManagement.domain.ShodroneRoles;

/**
 * Controller responsible for registering new {@link ShowProposalTemplate} instances
 * in the system. Ensures proper authorization before delegating to the service layer.
 */
public class RegisterTemplateController {
    private final AuthorizationService authz;
    private final TemplateManagementService templateService;

    /**
     * Constructs the controller with required dependencies from the persistence and
     * authorization contexts.
     */
    public RegisterTemplateController() {
        TemplateRepository templateRepo = PersistenceContext.repositories().templates();
        authz = AuthzRegistry.authorizationService();
        templateService = new TemplateManagementService(templateRepo);
    }

    /**
     * Attempts to register a new show proposal template in the system.
     *
     * @param templateName the name of the template (must be valid)
     * @param fileName     the associated file name (must end with .txt)
     * @return {@code true} if registration was successful, {@code false} otherwise
     * @throws UnauthenticatedException if the authenticated user does not have the necessary permissions.
     */
    public boolean registerTemplate(String templateName, String fileName) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_MANAGER);

        try{
            templateService.registerTemplate(templateName, fileName);
            return true;
        }catch (IllegalArgumentException e){
            return false;
        }
    }
}
