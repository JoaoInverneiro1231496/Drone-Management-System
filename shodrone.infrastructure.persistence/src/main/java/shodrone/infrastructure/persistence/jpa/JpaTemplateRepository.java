package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import shodrone.infrastructure.Application;
import shodrone.templateManagement.domain.ShowProposalTemplate;
import shodrone.templateManagement.repositories.TemplateRepository;

public class JpaTemplateRepository extends JpaAutoTxRepository<ShowProposalTemplate, Long, Long>
    implements TemplateRepository {

    public JpaTemplateRepository(final TransactionalContext autoTx) {
        super(autoTx, "id");
    }

    public JpaTemplateRepository(final String puName) {
        super(puName, Application.settings().extendedPersistenceProperties(), "id");
    }
}
