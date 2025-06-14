package shodrone.showProposalManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showProposalManagement.domain.ShowProposalBuilder;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.templateManagement.application.TemplateManagementService;
import shodrone.templateManagement.domain.ShowProposalTemplate;
import shodrone.templateManagement.repositories.TemplateRepository;
import shodrone.userManagement.domain.ShodroneRoles;

/**
 * Controller responsible for handling user interactions related to show proposal registration.
 * <p>
 * It enforces role-based authorization and delegates proposal creation to {@link ShowProposalManagementService}
 * and template retrieval to {@link TemplateManagementService}
 * </p>
 */
public class RegisterProposalController {
    private final AuthorizationService authz;
    private final ShowProposalManagementService showService;
    private final TemplateManagementService templateService;

    /**
     * Constructs the controller and initializes the services required for handling show proposals.
     */
    public RegisterProposalController() {
        this.authz = AuthzRegistry.authorizationService();
        ShowProposalRepository showRepository = PersistenceContext.repositories().showProposals();
        TemplateRepository templateRepository = PersistenceContext.repositories().templates();
        this.showService = new ShowProposalManagementService(new ShowProposalBuilder(), showRepository);
        this.templateService = new TemplateManagementService(templateRepository);
    }

    /**
     * Lists all available show proposal templates for selection during proposal registration.
     *
     * @return an iterable collection of {@link ShowProposalTemplate}
     */
    public Iterable<ShowProposalTemplate> templates() {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);
        return this.templateService.allTemplates();
    }

    /**
     * Registers a new show proposal using the given parameters.
     *
     * @param showRequest the associated {@link ShowRequest}
     * @param address     the address where the show is proposed
     * @param height      the altitude of the show
     * @param coordinates the gps coordinates where the show is proposed
     * @param duration    duration of the show in minutes
     * @param date        date of the show (e.g., "01/06/2025")
     * @param time        time of the show (e.g., "20:30")
     * @param droneQtd    number of drones required for the show
     * @param template    template to be used for the show
     * @return {@code true} if the proposal was successfully registered, {@code false} if validation fails
     */
    public boolean registerProposal(ShowRequest showRequest, String address, int height, String coordinates, int duration,
                                    String date, String time, int droneQtd, ShowProposalTemplate template) {

        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        try {
            // Register the show proposal
            showService.registerProposal(showRequest, address, height, coordinates, duration, date, time, droneQtd, template);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

}
