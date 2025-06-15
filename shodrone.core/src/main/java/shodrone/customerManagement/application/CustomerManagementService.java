package shodrone.customerManagement.application;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerBuilder;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.userManagement.domain.ShodroneUser;

/**
 * Application service responsible for managing the registration of new {@link Customer} entities.
 *
 * This service uses a {@link CustomerBuilder} to construct customers and persists them using
 * the provided {@link CustomerRepository}.
 */
public class CustomerManagementService {
    private final CustomerBuilder customerBuilder;
    private final CustomerRepository customerRepository;

    /**
     * Constructs a new {@code CustomerManagementService}.
     *
     * @param customerBuilder    the builder used to assemble customer data
     * @param customerRepository the repository used to persist customers
     */
    public CustomerManagementService(CustomerBuilder customerBuilder, CustomerRepository customerRepository) {
        this.customerBuilder = customerBuilder;
        this.customerRepository = customerRepository;
    }

    /**
     * Adds a representative to the customer currently being built.
     *
     * @param user     the Shodrone user to associate as a representative
     * @param position the representative's position (must match an enum value)
     * @return {@code true} if the representative was successfully added, {@code false} otherwise
     */
    public boolean addRepresentative(ShodroneUser user, String position) {
        try{
            this.customerBuilder.withRepresentative(user, position);
            return true;
        }catch (IllegalArgumentException e){
            return false;
        }
    }

    /**
     * Registers a new customer with the provided data.
     *
     * @param customerName the customer's name
     * @param address      the customer's address
     * @param vat          the customer's VAT number
     * @param membership   the customer's membership type
     * @return the persisted {@link Customer} entity
     */
    public Customer registerCustomer(String customerName, String address, String vat, CustomerMembership membership) {
        this.customerBuilder.withName(customerName).withAddress(address).withVAT(vat).withMembership(membership);
        Customer customer = customerBuilder.build();
        customerBuilder.reset();
        return this.customerRepository.save(customer);
    }

    /**
     * Retrieves all customers stored in the repository.
     *
     * @return an {@link Iterable} collection of {@link Customer} instances
     */
    public Iterable<Customer> allCustomers() {
        return customerRepository.findAll();
    }

    /**
     * Retrieves the customer that a system user is associated with.
     *
     * @return the customer that the user is associated with
     */
    public Customer customerByUser(SystemUser systemUser) {
        return customerRepository.findByUser(systemUser.email().toString());
    }

    public Customer customerByEmail(String email) {
        return customerRepository.findByUser(email);
    }
}
