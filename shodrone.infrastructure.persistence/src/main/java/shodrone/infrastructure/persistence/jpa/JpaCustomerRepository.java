package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import jakarta.persistence.TypedQuery;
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

    @Override
    public Customer findByUser(String email) {
        final TypedQuery<Customer> query = createQuery(
                "SELECT c FROM Customer c " +
                        "JOIN c.representatives r " +
                        "JOIN r.shodroneUser su " +
                        "JOIN su.systemUser sys " +
                        "WHERE sys.username = :email",
                Customer.class
        );
        query.setParameter("email", Username.valueOf(email));
        return query.getSingleResult();
    }
}
