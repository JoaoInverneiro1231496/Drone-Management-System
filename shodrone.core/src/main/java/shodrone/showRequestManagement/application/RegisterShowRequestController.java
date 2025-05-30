package shodrone.showRequestManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.customerManagement.application.CustomerManagementService;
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

/**
 * Controller responsible for handling the user-facing logic of registering new {@link ShowRequest} instances.
 * <p>
 * This controller manages authentication, retrieves necessary domain entities, and delegates the actual
 * business logic to the {@link ShowRequestManagementService}.
 * </p>
 *
 * <p>
 * It ensures that only users with the appropriate roles are allowed to register new show requests.
 * </p>
 */
public class RegisterShowRequestController {
    private final AuthorizationService authz;
    private final ShowRequestManagementService showRequestManagementService;
    private final CustomerManagementService customerManagementService;
    private final ShodroneUserService shodroneUserService;

    /**
     * Constructs a new controller instance using default repository implementations
     * retrieved from the {@link PersistenceContext}.
     */
    public RegisterShowRequestController() {
        ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();
        ShodroneUserRepository shodroneUserRepository = PersistenceContext.repositories().shodroneUsers();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();

        this.authz = AuthzRegistry.authorizationService();
        this.showRequestManagementService = new ShowRequestManagementService(new ShowRequestBuilder(), showRequestRepository);
        this.customerManagementService = new CustomerManagementService(new CustomerBuilder(), customerRepository);
        this.shodroneUserService = new ShodroneUserService(null, shodroneUserRepository);
    }

    /**
     * Retrieves a list of all customers in the system.
     *
     * @return an iterable of {@link Customer} entities
     */
    public Iterable<Customer> getListOfCustomers(){
        return customerManagementService.allCustomers();
    }

    /**
     * Retrieves the {@link ShodroneUser} associated with a given authenticated {@link SystemUser}.
     *
     * @param systemUser the system user to look up
     * @return the corresponding {@code ShodroneUser}
     */
    public ShodroneUser getShodroneUser(SystemUser systemUser) {return shodroneUserService.getShodroneUser(systemUser);}

    /**
     * Attempts to register a new {@link ShowRequest} based on user-provided information.
     * <p>
     * Only users with the {@code POWER_USER} or {@code CRM_COLLABORATOR} roles are authorized to register.
     * </p>
     *
     * @param customer           the customer for whom the show request is being registered
     * @param address            the location of the show
     * @param height             the height at which the drones will operate
     * @param duration           the duration of the show (in minutes)
     * @param date               the date of the show (yyyy-MM-dd)
     * @param time               the time of the show (HH:mm)
     * @param droneQtd           number of drones requested
     * @param descriptionFile    file path or name for the show description
     * @param customerMembership the membership level of the customer
     * @return {@code true} if the registration succeeds, {@code false} if an error occurs
     */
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
