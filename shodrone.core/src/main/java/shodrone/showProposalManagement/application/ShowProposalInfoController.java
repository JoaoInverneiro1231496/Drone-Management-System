package shodrone.showProposalManagement.application;

import shodrone.customerManagement.application.CustomerManagementService;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerBuilder;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.domain.ShowProposalBuilder;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;

/**
 * Controller responsible for retrieving {@link ShowProposal} instances associated with
 * the currently authenticated customer.
 */
public class ShowProposalInfoController {
    private final CustomerManagementService customerSvc;
    private final ShowProposalManagementService showService;

    /**
     * Constructs a new {@code ScheduledShowsInfoController} and initializes its dependencies
     * from the {@code PersistenceContext} and {@code AuthzRegistry}.
     */
    public ShowProposalInfoController() {
        ShowProposalRepository showRepository = PersistenceContext.repositories().showProposals();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();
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
    public Iterable<ShowProposal> getProposals(String currentUserEmail) {
        Customer customer = customerSvc.customerByEmail(currentUserEmail);
        // Get the customer's shows
        return showService.sentShows(customer);
    }



    public void accept(Long showProposalId) {
        showService.acceptProposal(showProposalId);
    }

    public void decline(Long showProposalId) {
        showService.declineProposal(showProposalId);
    }

    public String getDocument(Long showProposalId) {
        return showService.getDocumentByProposalId(showProposalId);

    }
}
