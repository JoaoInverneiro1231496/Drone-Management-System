package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import jakarta.persistence.TypedQuery;
import shodrone.dslManagement.domain.DSLVersion;
import shodrone.dslManagement.repositories.DSLVersionRepository;
import shodrone.infrastructure.Application;

public class JpaDSLVersionRepository extends JpaAutoTxRepository<DSLVersion, Long, Long>
        implements DSLVersionRepository {

    public JpaDSLVersionRepository(final TransactionalContext autoTx) {
        super(autoTx, "id");
    }

    public JpaDSLVersionRepository(final String puName) {
        super(puName, Application.settings().extendedPersistenceProperties(), "id");
    }
}
