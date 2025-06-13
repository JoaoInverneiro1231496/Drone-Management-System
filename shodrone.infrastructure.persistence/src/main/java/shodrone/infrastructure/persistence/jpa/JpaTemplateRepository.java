package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import jakarta.persistence.TypedQuery;
import shodrone.infrastructure.Application;
import shodrone.showProposalPluginManagement.domain.ShowProposalPlugin;
import shodrone.templateManagement.domain.ShowProposalTemplate;
import shodrone.templateManagement.domain.TemplateName;
import shodrone.templateManagement.repositories.TemplateRepository;

public class JpaTemplateRepository extends JpaAutoTxRepository<ShowProposalTemplate, Long, Long>
    implements TemplateRepository {

    public JpaTemplateRepository(final TransactionalContext autoTx) {
        super(autoTx, "id");
    }

    public JpaTemplateRepository(final String puName) {
        super(puName, Application.settings().extendedPersistenceProperties(), "id");
    }

    @Override
    public ShowProposalPlugin findShowProposalPluginByTemplateName(String templateName) {
        final TypedQuery<ShowProposalPlugin> query = createQuery(
                "SELECT t.plugin FROM ShowProposalTemplate t " +
                        "WHERE t.name = :templateName",
                ShowProposalPlugin.class
        );
        query.setParameter("templateName", TemplateName.valueOf(templateName));
        return query.getSingleResult();
    }
}
