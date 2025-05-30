package shodrone.customerManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.Role;
import shodrone.customerManagement.domain.CustomerBuilder;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.userManagement.application.ShodroneUserService;
import shodrone.userManagement.domain.ShodroneRoles;
import shodrone.userManagement.domain.ShodroneUser;
import shodrone.userManagement.repositories.ShodroneUserRepository;

import java.util.HashSet;
import java.util.Set;

/**
 * Controller responsible for handling customer registration and representative creation.
 * <p>
 * It enforces role-based authorization and delegates user creation to {@link ShodroneUserService}
 * and customer construction/persistence to {@link CustomerManagementService}.
 */
public class RegisterCustomerController {
    private final AuthorizationService authz;
    private final ShodroneUserService shodroneUserSvc;
    private final CustomerManagementService customerSvc;

    /**
     * Constructs a new {@code RegisterCustomerController}, initializing required services.
     */
    public RegisterCustomerController() {
        UserManagementService userSvc = AuthzRegistry.userService();
        ShodroneUserRepository userRepository = PersistenceContext.repositories().shodroneUsers();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();
        this.authz = AuthzRegistry.authorizationService();
        this.shodroneUserSvc = new ShodroneUserService(userSvc, userRepository);
        this.customerSvc = new CustomerManagementService(new CustomerBuilder(), customerRepository);
    }

    /**
     * Creates a new Shodrone user and assigns them as a representative for a customer.
     *
     * @param firstName   the representative's first name
     * @param lastName    the representative's last name
     * @param email       the representative's email address
     * @param password    the representative's password
     * @param phoneNumber the representative's phone number
     * @param position    the role/position of the representative
     * @return {@code true} if the representative was successfully added, {@code false} otherwise
     */
    public boolean makeRepresentative(String firstName, String lastName, String email, String password, String phoneNumber, String position) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        try{
            Set<Role> roles = new HashSet<>();
            roles.add(ShodroneRoles.CUSTOMER);

            // Create the shodrone user
            ShodroneUser shodroneUser = shodroneUserSvc.registerShodroneUser(firstName, lastName, email, password, phoneNumber, roles);

            // Assign as representative
            return customerSvc.addRepresentative(shodroneUser, position);
        }catch (IllegalArgumentException e){
            return false;
        }
    }

    /**
     * Registers a new customer using the provided information.
     *
     * @param customerName the customer's name
     * @param address      the customer's physical address
     * @param vat          the VAT number of the customer
     * @param membership   the type of membership assigned to the customer
     * @return {@code true} if registration was successful, {@code false} otherwise
     */
    public boolean registerCustomer(String customerName, String address, String vat, CustomerMembership membership) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        try{
            // Register the customer
            customerSvc.registerCustomer(customerName, address, vat, membership);
            return true;
        }catch (IllegalArgumentException e){
            return false;
        }
    }
}
