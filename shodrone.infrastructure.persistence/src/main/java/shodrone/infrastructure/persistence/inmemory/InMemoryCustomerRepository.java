package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.VATNumber;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.userManagement.domain.ShodroneUser;

public class InMemoryCustomerRepository extends InMemoryDomainRepository<Customer, VATNumber>
    implements CustomerRepository {

    static {
        InMemoryInitializer.init();
    }

    @Override
    public Customer findByUser(String email) {
        for(Customer customer : findAll()) {
            if(customer.hasRepresentative(email)) return customer;
        }

        return null;
    }
}
