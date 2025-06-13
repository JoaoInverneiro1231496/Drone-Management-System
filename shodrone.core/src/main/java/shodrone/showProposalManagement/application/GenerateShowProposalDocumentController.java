package shodrone.showProposalManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.domain.ShowProposalBuilder;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.userManagement.domain.ShodroneRoles;

public class GenerateShowProposalDocumentController {

    private final AuthorizationService authz;
    private final ShowProposalManagementService showService;

    /**
     * Constructs a new {@code AddVideoController} and initializes its dependencies
     * from the {@code PersistenceContext} and {@code AuthzRegistry}.
     */
    public GenerateShowProposalDocumentController() {
        ShowProposalRepository showRepository = PersistenceContext.repositories().showProposals();
        this.authz = AuthzRegistry.authorizationService();
        this.showService = new ShowProposalManagementService(new ShowProposalBuilder(), showRepository);
    }

    public Iterable<ShowProposal> getShowProposals() {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_MANAGER);

        return showService.getTestedShowProposals();
    }

    public boolean addDocument(ShowProposal proposal) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_MANAGER);

        String createdDocument = showService.generateShowProposalDocument(proposal);

        try {
            if (createdDocument != null) {
                showService.addDocument(proposal, createdDocument);
                return true;
            }
            return false;
        }catch (IllegalArgumentException e){
            return false;
        }
    }
}
