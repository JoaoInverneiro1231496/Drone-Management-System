package shodrone.customerManagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.VATNumber;

public interface CustomerRepository extends DomainRepository<VATNumber, Customer> {
    Customer findByUser(String email);
}
