package shodrone.showProposalManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import org.apache.commons.io.FilenameUtils;
import shodrone.figureManagement.application.FigureManagerService;
import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.pluginManagement.application.PluginService;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.userManagement.domain.ShodroneRoles;

import java.util.List;
import java.util.Map;

/**
 * Controller responsible for managing the addition of figures to customer show proposals.
 * <p>
 * It provides access to available show proposals and exclusive figure catalogues, while ensuring
 * appropriate authorization for each operation. The controller delegates operations to the underlying application
 * services and repositories.
 * </p>
 */
public class AddFigureToProposalController {

    private final AuthorizationService authz;
    private final ShowProposalManagementService showProposalSvc;
    private final FigureManagerService figureSvc;
    private final PluginService pluginSvc;

    /**
     * Constructs a new {@code AddFigureToProposalController}, initializing the show proposal and figure management services
     * with their corresponding repositories.
     */
    public AddFigureToProposalController() {
        ShowProposalRepository showRepository = PersistenceContext.repositories().showProposals();
        FigureRepository figureRepository = PersistenceContext.repositories().figures();

        this.authz = AuthzRegistry.authorizationService();
        this.showProposalSvc = new ShowProposalManagementService(null, showRepository, new PluginService());
        this.figureSvc = new FigureManagerService(null, figureRepository, null);
        this.pluginSvc = new PluginService();
    }

    /**
     * Retrieves all available show proposals in the system.
     * <p>
     * Requires the authenticated user to have either {@code POWER_USER} or {@code CRM_COLLABORATOR} roles.
     * </p>
     *
     * @return an {@code Iterable} of all {@link ShowProposal} entities
     */
    public Iterable<ShowProposal> getAllProposals() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return showProposalSvc.allProposals();
    }

    public List<String> getFigureDroneTypes(Figure figure) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return pluginSvc.getDroneTypes("dsl", FilenameUtils.getBaseName(figure.dslVersion().pluginFile()), figure.dsl().toString());
    }

    public boolean validateFigureCompatibility(ShowProposal proposal, Figure figure) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return showProposalSvc.validateFigureCompatibility(proposal, getFigureDroneTypes(figure));
    }

    /**
     * Retrieves the exclusive figure catalogue for a given show proposal.
     * <p>
     * This provides a list of available figures that are exclusive to the given proposal.
     * Requires the authenticated user to have either {@code POWER_USER} or {@code CRM_COLLABORATOR} roles.
     * </p>
     *
     * @param proposal the proposal for which the exclusive figure catalogue is to be retrieved
     * @return a list of {@link Figure} entities available exclusively for the proposal
     */
    public List<Figure> getExclusiveCatalogue(ShowProposal proposal) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return figureSvc.exclusiveCatalogue(proposal);
    }

    /**
     * Adds a figure to a given show proposal.
     * <p>
     * This method attempts to add the figure to the specified proposal. If the addition is not successful
     * due to invalid input or an invalid proposal state, {@code false} is returned.
     * Requires the authenticated user to have either {@code POWER_USER} or {@code CRM_COLLABORATOR} roles.
     * </p>
     *
     * @param proposal the show proposal to which the figure will be added
     * @param figure  the figure to add
     * @return {@code true} if the figure was successfully added; {@code false} otherwise
     */
    public boolean addFigureToProposal(ShowProposal proposal, Figure figure, Map<String, String> modelTypeMap) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        try {
            showProposalSvc.addFigureToProposal(proposal, figure, modelTypeMap);
            return true;
        } catch(IllegalArgumentException e) {
            System.out.println("Error adding figure to proposal: " + e.getMessage());
            return false;
        }
    }

//    /**
//     * Adds a list of figures to a given show proposal.
//     * <p>
//     * This method attempts to add the figures to the specified proposal. If the addition is not successful
//     * due to invalid input or an invalid proposal state, {@code false} is returned.
//     * Requires the authenticated user to have either {@code POWER_USER} or {@code CRM_COLLABORATOR} roles.
//     * </p>
//     *
//     * @param proposal the show proposal to which figures will be added
//     * @param figures  the list of figures to add
//     * @return {@code true} if the figures were successfully added; {@code false} otherwise
//     */
//    public boolean addFigureToProposal(ShowProposal proposal, List<Figure> figures) {
//        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);
//
//        try {
//            showProposalSvc.addFigureToProposal(proposal, figures);
//            return true;
//        } catch(IllegalArgumentException e) {
//            System.out.println("Error adding figure to proposal: " + e.getMessage());
//            return false;
//        }
//    }
}