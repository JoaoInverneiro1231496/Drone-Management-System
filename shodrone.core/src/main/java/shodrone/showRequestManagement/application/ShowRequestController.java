package shodrone.showRequestManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showRequestManagement.domain.*;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;
import shodrone.userManagement.domain.ShodroneRoles;

public class ShowRequestController {
    private final AuthorizationService authz;
    private final ShowRequestManagementService showRequestManagementService;

    public ShowRequestController() {
        ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();

        this.authz = AuthzRegistry.authorizationService();
        this.showRequestManagementService = new ShowRequestManagementService(new ShowRequestBuilder(), showRequestRepository);
    }

    public boolean registerShowRequest(Customer customer, String address, int height, int duration, String date, String time, int droneQtd, String descriptionFile, CustomerMembership customerMembership) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        try {
            showRequestManagementService.registerShowRequest(customer, address, height, duration, date, time, droneQtd, descriptionFile, customerMembership);
            return true;
        }catch(IllegalArgumentException e) {
            return false;
        }
    }
}
