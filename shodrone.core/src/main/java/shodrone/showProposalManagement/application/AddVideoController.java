package shodrone.showProposalManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.customerManagement.application.CustomerManagementService;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerBuilder;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.domain.ShowProposalBuilder;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.userManagement.domain.ShodroneRoles;

/**
 * Controller responsible for managing the association of simulation video links with {@link ShowProposal} entities.
 * <p>
 * This controller ensures only authorized users can view customers, fetch proposals missing videos,
 * and attach new video links. It coordinates with domain services and repositories.
 * </p>
 */
public class AddVideoController {
    private final AuthorizationService authz;
    private final CustomerManagementService customerSvc;
    private final ShowProposalManagementService showService;

    /**
     * Constructs a new {@code AddVideoController} and initializes its dependencies
     * from the {@code PersistenceContext} and {@code AuthzRegistry}.
     */
    public AddVideoController() {
        ShowProposalRepository showRepository = PersistenceContext.repositories().showProposals();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();
        this.authz = AuthzRegistry.authorizationService();
        this.customerSvc = new CustomerManagementService(new CustomerBuilder(), customerRepository);
        this.showService = new ShowProposalManagementService(new ShowProposalBuilder(), showRepository, null);
    }

    /**
     * Retrieves all customers registered in the system.
     *
     * @return an iterable of all {@link Customer} instances
     */
    public Iterable<Customer> getAllCustomers() {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);
        return customerSvc.allCustomers();
    }

    /**
     * Retrieves all {@link ShowProposal} instances for the given customer that do not yet have an associated video.
     *
     * @param customer the customer whose proposals are to be fetched
     * @return an iterable of {@link ShowProposal} instances without video links
     */
    public Iterable<ShowProposal> getProposals(Customer customer) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);
        return showService.showProposalsWithoutVideo(customer);
    }

    /**
     * Adds a simulation video link to the given show proposal.
     *
     * @param proposal the {@link ShowProposal} to which the video will be added
     * @param video    the video URL string
     * @return {@code true} if the video was successfully added, {@code false} if an error occurred
     */
    public boolean addVideo(ShowProposal proposal, String video) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        try {
            showService.addVideo(proposal, video);
            return true;
        }catch (IllegalArgumentException e){
            return false;
        }
    }
}
