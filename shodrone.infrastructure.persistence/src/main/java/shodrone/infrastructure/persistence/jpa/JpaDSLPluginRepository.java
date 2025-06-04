package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import shodrone.DSLPluginManagement.domain.DSLPlugin;
import shodrone.DSLPluginManagement.repositories.DSLPluginRepository;
import shodrone.infrastructure.Application;

public class JpaDSLPluginRepository extends JpaAutoTxRepository<DSLPlugin, Long, Long>
    implements DSLPluginRepository {

    public JpaDSLPluginRepository(final TransactionalContext autoTx) {
        super(autoTx, "id");
    }

    public JpaDSLPluginRepository(final String puName) {
        super(puName, Application.settings().extendedPersistenceProperties(), "id");
    }

}
