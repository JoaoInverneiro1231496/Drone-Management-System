package shodrone.customerManagement.application;

import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.infrastructure.persistence.PersistenceContext;

/**
 * Service class responsible for retrieving customer data from the persistence layer.
 * <p>
 * This service provides access to a list of all customers by interacting with the
 * {@link CustomerRepository}. It is typically used by the application layer to present
 * customer data in user interfaces or perform operations that require customer selection.
 * </p>
 */
public class ListCustomerService {
    private final CustomerRepository customerRepository = PersistenceContext.repositories().customers();

    /**
     * Retrieves all customers stored in the repository.
     *
     * @return an {@link Iterable} collection of {@link Customer} instances
     */
    public Iterable<Customer> allCustomers() {
        return customerRepository.findAll();
    }
}
