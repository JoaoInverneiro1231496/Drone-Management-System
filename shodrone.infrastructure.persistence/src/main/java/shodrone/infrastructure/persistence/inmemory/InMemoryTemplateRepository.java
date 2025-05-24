package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.templateManagement.domain.ShowProposalTemplate;
import shodrone.templateManagement.repositories.TemplateRepository;

public class InMemoryTemplateRepository extends InMemoryDomainRepository<ShowProposalTemplate, Long>
    implements TemplateRepository {

    static {
        InMemoryInitializer.init();
    }
}
