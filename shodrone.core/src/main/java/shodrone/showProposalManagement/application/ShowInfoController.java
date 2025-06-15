package shodrone.showProposalManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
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
 * Controller responsible for retrieving {@link ShowProposal} instances associated with
 * the currently authenticated customer.
 */
public class ShowInfoController {
    private final AuthorizationService authz;
    private final CustomerManagementService customerSvc;
    private final ShowProposalManagementService showService;

    /**
     * Constructs a new {@code ShowInfoController} and initializes its dependencies
     * from the {@code PersistenceContext} and {@code AuthzRegistry}.
     */
    public ShowInfoController() {
        ShowProposalRepository showRepository = PersistenceContext.repositories().showProposals();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();
        this.authz = AuthzRegistry.authorizationService();
        this.customerSvc = new CustomerManagementService(new CustomerBuilder(), customerRepository);
        this.showService = new ShowProposalManagementService(new ShowProposalBuilder(), showRepository);
    }

    /**
     * Retrieves all {@link ShowProposal} instances associated with the authenticated customer.
     * <p>
     * This method enforces that the user has one of the allowed roles and then fetches
     * the proposals linked to the customer's identity.
     * </p>
     *
     * @return an iterable collection of the customer's show proposals
     */
    public Iterable<ShowProposal> getProposals() {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CUSTOMER);

        // Get the system user
        SystemUser user = authz.session().get().authenticatedUser();

        // Get the customer associated with the user
        Customer customer = customerSvc.customerByUser(user);

        // Get the customer's shows
        return showService.shows(customer);
    }


    public Iterable<ShowProposal> getProposals(String currentUserEmail) {
        Customer customer = customerSvc.customerByEmail(currentUserEmail);

        // Get the customer's shows
        return showService.shows(customer);
    }
}
