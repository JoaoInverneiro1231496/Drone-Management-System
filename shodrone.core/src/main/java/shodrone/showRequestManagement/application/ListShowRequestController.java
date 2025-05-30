package shodrone.showRequestManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.customerManagement.application.CustomerManagementService;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerBuilder;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;
import shodrone.userManagement.domain.ShodroneRoles;

/**
 * Controller for listing {@link ShowRequest} entities associated with specific customers.
 * <p>
 * This controller is responsible for retrieving all customers and their associated show requests,
 * while enforcing appropriate access control via role-based authorization.
 * </p>
 *
 * <p>
 * Only users with roles {@code POWER_USER} or {@code CRM_COLLABORATOR} are permitted to retrieve show requests.
 * </p>
 */
public class ListShowRequestController {
    private final AuthorizationService authz;
    private final FilterShowRequestService filterShowRequestService;
    private final CustomerManagementService customerManagementService;

    /**
     * Constructs a new {@code ListShowRequestController}, initializing required services
     * and repositories from the {@link PersistenceContext}.
     */
    public ListShowRequestController() {
        ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();

        this.authz = AuthzRegistry.authorizationService();
        this.filterShowRequestService = new FilterShowRequestService(showRequestRepository);
        this.customerManagementService = new CustomerManagementService(new CustomerBuilder(),customerRepository);
    }

    /**
     * Retrieves a list of all customers registered in the system.
     *
     * @return an iterable collection of {@link Customer} entities
     */
    public Iterable<Customer> getAllCustomers() {
        return customerManagementService.allCustomers();
    }

    /**
     * Retrieves all {@link ShowRequest} instances associated with a specific customer,
     * provided the currently authenticated user has the required role.
     *
     * @param customer the customer whose show requests are being queried
     * @return an iterable collection of show requests linked to the given customer
     * @throws SecurityException if the user does not have the appropriate role
     */
    public Iterable<ShowRequest> getShowRequests(Customer customer) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        Iterable<ShowRequest> showRequests = filterShowRequestService.getAllShowRequests();

        return FilterShowRequestService.filterShowRequests(showRequests, customer);
    }
}
