package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.showProposalPlugin.domain.ShowProposalPlugin;
import shodrone.showProposalPlugin.repositories.ShowProposalPluginRepository;

public class InMemoryShowProposalPluginRepository extends InMemoryDomainRepository<ShowProposalPlugin, Long>
        implements ShowProposalPluginRepository {

    static {
        InMemoryInitializer.init();
    }
}
