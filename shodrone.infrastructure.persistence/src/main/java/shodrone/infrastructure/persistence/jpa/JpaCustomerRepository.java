package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.VATNumber;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.infrastructure.Application;

public class JpaCustomerRepository extends JpaAutoTxRepository<Customer, VATNumber, VATNumber>
    implements CustomerRepository {

    public JpaCustomerRepository(final TransactionalContext autoTx) {
        super(autoTx, "vat_number");
    }

    public JpaCustomerRepository(final String puName) {
        super(puName, Application.settings().extendedPersistenceProperties(), "vat_number");
    }
}
