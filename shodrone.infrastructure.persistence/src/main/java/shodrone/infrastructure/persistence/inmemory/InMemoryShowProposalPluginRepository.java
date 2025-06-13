package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.showProposalPluginManagement.domain.ShowProposalPlugin;
import shodrone.showProposalPluginManagement.repositories.ShowProposalPluginRepository;
import shodrone.templateManagement.domain.ShowProposalTemplate;

public class InMemoryShowProposalPluginRepository extends InMemoryDomainRepository<ShowProposalPlugin, Long>
        implements ShowProposalPluginRepository {

    static {
        InMemoryInitializer.init();
    }

}
