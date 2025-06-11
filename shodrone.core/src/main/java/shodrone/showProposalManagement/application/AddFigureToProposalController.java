package shodrone.showProposalManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.figureManagement.application.FigureManagerService;
import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.userManagement.domain.ShodroneRoles;

import java.util.List;

public class AddFigureToProposalController {

    private final AuthorizationService authz;
    private final ShowProposalManagementService showProposalSvc;
    private final FigureManagerService figureSvc;

    public AddFigureToProposalController() {
        ShowProposalRepository showRepository = PersistenceContext.repositories().showProposals();
        FigureRepository figureRepository = PersistenceContext.repositories().figures();

        this.authz = AuthzRegistry.authorizationService();
        this.showProposalSvc = new ShowProposalManagementService(null, showRepository);
        this.figureSvc = new FigureManagerService(null, figureRepository, null);
    }

    public Iterable<ShowProposal> getAllProposals() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);
        return showProposalSvc.allProposals();
    }

    public List<Figure> getExclusiveCatalogue(ShowProposal proposal) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);
        return figureSvc.exclusiveCatalogue(proposal);
    }

    public boolean addFigureToProposal(ShowProposal proposal, List<Figure> figures) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);
        try {
            showProposalSvc.addFigureToProposal(proposal, figures);
            return true;
        } catch(IllegalArgumentException e) {
            System.out.println("Error adding figure to proposal: " + e.getMessage());
            return false;
        }
    }
}
