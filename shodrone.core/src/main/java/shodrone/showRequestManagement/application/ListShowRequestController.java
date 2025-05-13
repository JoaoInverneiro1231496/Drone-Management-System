package shodrone.showRequestManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.customerManagement.application.ListCustomerService;
import shodrone.customerManagement.domain.Customer;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;
import shodrone.userManagement.domain.ShodroneRoles;

public class ListShowRequestController {
    private final AuthorizationService authz;
    private final FilterShowRequestService filterShowRequestService;
    private final ListCustomerService listCustomerService;

    public ListShowRequestController() {
        ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();

        this.authz = AuthzRegistry.authorizationService();
        this.filterShowRequestService = new FilterShowRequestService(showRequestRepository);
        this.listCustomerService = new ListCustomerService();
    }

    public Iterable<Customer> getAllCustomers() {
        return listCustomerService.allCustomers();
    }

    public Iterable<ShowRequest> getShowRequests(Customer customer) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        Iterable<ShowRequest> showRequests = filterShowRequestService.getAllShowRequests();

        return FilterShowRequestService.filterShowRequests(showRequests, customer);
    }
}
