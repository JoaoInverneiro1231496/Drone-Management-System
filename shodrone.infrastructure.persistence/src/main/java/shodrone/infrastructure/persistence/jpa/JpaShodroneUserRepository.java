package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import shodrone.infrastructure.Application;
import shodrone.userManagement.domain.ShodroneUser;
import shodrone.userManagement.repositories.ShodroneUserRepository;

public class JpaShodroneUserRepository extends JpaAutoTxRepository<ShodroneUser, Long, Long>
    implements ShodroneUserRepository {

    public JpaShodroneUserRepository(final TransactionalContext autoTx) {
        super(autoTx, "id");
    }

    public JpaShodroneUserRepository(final String puName) {
        super(puName, Application.settings().extendedPersistenceProperties(), "id");
    }
}
