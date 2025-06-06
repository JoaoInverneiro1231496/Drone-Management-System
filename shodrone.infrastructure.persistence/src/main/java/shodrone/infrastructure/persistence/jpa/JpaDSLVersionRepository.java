package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import jakarta.persistence.TypedQuery;
import shodrone.DSLVersionManagement.domain.DSLVersion;
import shodrone.DSLVersionManagement.repositories.DSLVersionRepository;
import shodrone.infrastructure.Application;

public class JpaDSLVersionRepository extends JpaAutoTxRepository<DSLVersion, Long, Long>
        implements DSLVersionRepository {

    public JpaDSLVersionRepository(final TransactionalContext autoTx) {
        super(autoTx, "id");
    }

    public JpaDSLVersionRepository(final String puName) {
        super(puName, Application.settings().extendedPersistenceProperties(), "id");
    }

    @Override
    public Iterable<DSLVersion> findWithoutPlugin() {
        final TypedQuery<DSLVersion> query = createQuery(
                "SELECT d FROM DSLVersion d " +
                        "WHERE d NOT IN (SELECT DISTINCT p.version FROM DSLPlugin p)",
                DSLVersion.class
        );
        return query.getResultList();
    }

    @Override
    public Iterable<DSLVersion> findWithPlugin() {
        final TypedQuery<DSLVersion> query = createQuery(
                "SELECT d FROM DSLVersion d " +
                        "WHERE d IN (SELECT DISTINCT p.version FROM DSLPlugin p)",
                DSLVersion.class
        );
        return query.getResultList();
    }
}
