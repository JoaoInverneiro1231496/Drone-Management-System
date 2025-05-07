package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.VATNumber;
import shodrone.customerManagement.repositories.CustomerRepository;

public class InMemoryCustomerRepository extends InMemoryDomainRepository<Customer, VATNumber>
    implements CustomerRepository {

    static {
        InMemoryInitializer.init();
    }

}
