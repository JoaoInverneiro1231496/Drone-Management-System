package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.showProposalPluginManagement.domain.ShowProposalPlugin;
import shodrone.templateManagement.domain.ShowProposalTemplate;
import shodrone.templateManagement.repositories.TemplateRepository;

public class InMemoryTemplateRepository extends InMemoryDomainRepository<ShowProposalTemplate, Long>
    implements TemplateRepository {

    static {
        InMemoryInitializer.init();
    }

    @Override
    public ShowProposalPlugin findShowProposalPluginByTemplateName(String templateName) {
        for (ShowProposalTemplate template : findAll()) {
            if (template.name().toString().equals(templateName)) {
                return template.plugin();
            }
        }
        return null; // ou Optional.empty() se preferires
    }
}
