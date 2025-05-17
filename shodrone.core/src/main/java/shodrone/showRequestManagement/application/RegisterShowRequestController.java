package shodrone.showRequestManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.customerManagement.application.CustomerManagerService;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerBuilder;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showRequestManagement.domain.*;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;
import shodrone.userManagement.application.ShodroneUserService;
import shodrone.userManagement.domain.ShodroneRoles;
import shodrone.userManagement.domain.ShodroneUser;
import shodrone.userManagement.repositories.ShodroneUserRepository;

public class RegisterShowRequestController {
    private final AuthorizationService authz;
    private final ShowRequestManagementService showRequestManagementService;
    private final CustomerManagerService customerManagerService;
    private final ShodroneUserService shodroneUserService;


    public RegisterShowRequestController() {
        ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();
        ShodroneUserRepository shodroneUserRepository = PersistenceContext.repositories().shodroneUsers();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();

        this.authz = AuthzRegistry.authorizationService();
        this.showRequestManagementService = new ShowRequestManagementService(new ShowRequestBuilder(), showRequestRepository, shodroneUserRepository, customerRepository);
        this.customerManagerService = new CustomerManagerService(new CustomerBuilder(), customerRepository);
        this.shodroneUserService = new ShodroneUserService(null, shodroneUserRepository);
    }

    public Iterable<Customer> getListOfCustomers(){
        return customerManagerService.allCustomers();
    }

    public ShodroneUser getShodroneUser(SystemUser systemUser) {
        return shodroneUserService.getShodroneUser(systemUser);
    }

    public boolean registerShowRequest(Customer customer, String address, int height, int duration, String date, String time, int droneQtd, String descriptionFile, CustomerMembership customerMembership) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        SystemUser author = authz.session().get().authenticatedUser();

        try {
            showRequestManagementService.registerShowRequest(customer, address, height, duration, date, time, droneQtd, descriptionFile, customerMembership, getShodroneUser(author));
            return true;
        }catch(IllegalArgumentException e) {
            return false;
        }
    }
}
