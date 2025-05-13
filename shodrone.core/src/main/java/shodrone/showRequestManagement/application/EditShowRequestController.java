package shodrone.showRequestManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.customerManagement.application.CustomerManagerService;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerBuilder;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showRequestManagement.domain.*;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;
import shodrone.userManagement.domain.ShodroneRoles;
import shodrone.userManagement.repositories.ShodroneUserRepository;

public class EditShowRequestController {
    private final AuthorizationService authz;
    private final ShowRequestManagementService showRequestManagementService;
    private final CustomerManagerService customerManagerService;
    private final FilterShowRequestService filterShowRequestService;


    public EditShowRequestController() {
        ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();
        ShodroneUserRepository shodroneUserRepository = PersistenceContext.repositories().shodroneUsers();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();

        this.authz = AuthzRegistry.authorizationService();
        this.showRequestManagementService = new ShowRequestManagementService(new ShowRequestBuilder(), showRequestRepository, shodroneUserRepository, customerRepository);
        this.customerManagerService = new CustomerManagerService(new CustomerBuilder(), customerRepository);
        this.filterShowRequestService = new FilterShowRequestService(showRequestRepository);
    }

    public Iterable<Customer> getListOfCustomers(){
        return customerManagerService.allCustomers();
    }

    public Iterable<ShowRequest> getShowRequests(Customer customer) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        Iterable<ShowRequest> showRequests = filterShowRequestService.getAllShowRequests();

        return FilterShowRequestService.filterShowRequests(showRequests, customer);
    }



    public boolean editShowRequest(ShowRequest showRequest, String address, int height, int duration, String date, String time, int droneQtd, String descriptionFile) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        try{
            showRequestManagementService.changeShowRequest(showRequest, address, height, duration, date, time, droneQtd, descriptionFile);
            return true;
        }catch (IllegalArgumentException e){
            System.out.println("Error editing show request: " + e.getMessage());
            return false;
        }
    }


}
