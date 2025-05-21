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

/**
 * Controller responsible for handling the editing of existing {@link ShowRequest} entities.
 * <p>
 * This controller provides methods to retrieve customers and their associated show requests,
 * as well as to apply modifications to selected show requests.
 * </p>
 * <p>
 * Only users with roles {@code POWER_USER} or {@code CRM_COLLABORATOR} are authorized to perform edits.
 * </p>
 */
public class EditShowRequestController {
    private final AuthorizationService authz;
    private final ShowRequestManagementService showRequestManagementService;
    private final CustomerManagerService customerManagerService;
    private final FilterShowRequestService filterShowRequestService;

    /**
     * Constructs a new {@code EditShowRequestController}, initializing required services and repositories.
     */
    public EditShowRequestController() {
        ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();
        ShodroneUserRepository shodroneUserRepository = PersistenceContext.repositories().shodroneUsers();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();

        this.authz = AuthzRegistry.authorizationService();
        this.showRequestManagementService = new ShowRequestManagementService(new ShowRequestBuilder(), showRequestRepository);
        this.customerManagerService = new CustomerManagerService(new CustomerBuilder(), customerRepository);
        this.filterShowRequestService = new FilterShowRequestService(showRequestRepository);
    }

    /**
     * Retrieves all customers from the system.
     *
     * @return an iterable collection of {@link Customer} instances
     */
    public Iterable<Customer> getListOfCustomers(){
        return customerManagerService.allCustomers();
    }

    /**
     * Retrieves all show requests associated with a given customer.
     * <p>
     * Requires the current authenticated user to have the {@code POWER_USER} or {@code CRM_COLLABORATOR} role.
     * </p>
     *
     * @param customer the customer whose show requests are to be retrieved
     * @return an iterable of {@link ShowRequest} instances linked to the given customer
     */
    public Iterable<ShowRequest> getShowRequests(Customer customer) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        Iterable<ShowRequest> showRequests = filterShowRequestService.getAllShowRequests();

        return FilterShowRequestService.filterShowRequests(showRequests, customer);
    }

    /**
     * Edits an existing show request with the provided new data.
     * <p>
     * Only authenticated users with the proper roles are allowed to perform this operation.
     * </p>
     *
     * @param showRequest     the show request to edit
     * @param address         the new address (nullable)
     * @param height          the new height, or -1 if unchanged
     * @param duration        the new duration, or -1 if unchanged
     * @param date            the new date (nullable)
     * @param time            the new time (nullable)
     * @param droneQtd        the new drone quantity, or -1 if unchanged
     * @param descriptionFile the new description file path (nullable)
     * @return {@code true} if the update was successful, {@code false} if an error occurred
     */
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
