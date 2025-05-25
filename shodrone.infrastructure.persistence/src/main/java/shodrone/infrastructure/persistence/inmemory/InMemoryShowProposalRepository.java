package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;

public class InMemoryShowProposalRepository extends InMemoryDomainRepository<ShowProposal, Long>
    implements ShowProposalRepository {

    static {
        InMemoryInitializer.init();
    }
}
