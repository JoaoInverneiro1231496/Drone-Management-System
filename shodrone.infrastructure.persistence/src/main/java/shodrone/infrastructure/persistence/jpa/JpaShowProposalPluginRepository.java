package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import shodrone.infrastructure.Application;
import shodrone.showProposalPluginManagement.domain.ShowProposalPlugin;
import shodrone.showProposalPluginManagement.repositories.ShowProposalPluginRepository;

public class JpaShowProposalPluginRepository extends JpaAutoTxRepository<ShowProposalPlugin, Long, Long>
        implements ShowProposalPluginRepository {

    public JpaShowProposalPluginRepository(final TransactionalContext autoTx) {
        super(autoTx, "id");
    }

    public JpaShowProposalPluginRepository(final String puName) {
        super(puName, Application.settings().extendedPersistenceProperties(), "id");
    }

}
