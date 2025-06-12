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
 * Controller responsible for handling the acceptance of show proposals by authorized users.
 */
public class AcceptProposalController {
    private final AuthorizationService authz;
    private final ShowProposalManagementService showProposalSvc;
    private final CustomerManagementService customerSvc;

    /**
     * Constructs a new {@code AcceptProposalController} with initialized services for customer
     * and show proposal management.
     */
    public AcceptProposalController(){
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();
        ShowProposalRepository showProposalRepository = PersistenceContext.repositories().showProposals();

        this.authz = AuthzRegistry.authorizationService();
        this.customerSvc = new CustomerManagementService(new CustomerBuilder(), customerRepository);
        this.showProposalSvc = new ShowProposalManagementService(new ShowProposalBuilder(), showProposalRepository, null);

    }

    /**
     * Retrieves all registered customers.
     * <p>
     * Requires the authenticated user to have either {@code POWER_USER} or {@code CRM_COLLABORATOR} roles.
     * </p>
     *
     * @return an {@code Iterable} of all {@link Customer} entities
     */
    public Iterable<Customer> getAllCustomers() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return customerSvc.allCustomers();
    }

    /**
     * Retrieves all show proposals associated with a given customer and with SENT status.
     * <p>
     * Requires the authenticated user to have either {@code POWER_USER} or {@code CRM_COLLABORATOR} roles.
     * </p>
     *
     * @param customer the customer whose show proposals are to be retrieved
     * @return an {@code Iterable} of {@link ShowProposal} entities
     */
    public Iterable<ShowProposal> getShowProposals(Customer customer) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return showProposalSvc.proposalsByCustomerAndStatus(customer, "SENT");
    }

    /**
     * Attempts to accept the specified show proposal.
     * <p>
     * Requires the authenticated user to have either {@code POWER_USER} or {@code CRM_COLLABORATOR} roles.
     * </p>
     *
     * @param proposal the {@link ShowProposal} to be accepted (must not be {@code null})
     * @return {@code true} if the proposal was successfully accepted; {@code false} otherwise
     * @throws IllegalArgumentException if the proposal cannot be accepted due to business rule violations
     */
    public boolean acceptProposal(ShowProposal proposal) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        try{
            showProposalSvc.acceptProposal(proposal);
            return true;
        }catch (IllegalArgumentException e){
            return false;
        }
    }

}
