package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;

import java.util.ArrayList;
import java.util.List;

public class InMemoryShowProposalRepository extends InMemoryDomainRepository<ShowProposal, Long>
    implements ShowProposalRepository {

    static {
        InMemoryInitializer.init();
    }

    @Override
    public Iterable<ShowProposal> findWithoutVideoByCustomer(String customerVAT) {
        List<ShowProposal> filteredShowProposals = new ArrayList<>();

        for(ShowProposal proposal : findAll()) {
            if(proposal.isForCustomer(customerVAT) && !proposal.hasVideo()) {
                filteredShowProposals.add(proposal);
            }
        }

        return filteredShowProposals;
    }

    @Override
    public Iterable<ShowProposal> findShowByCustomer(String customerVAT) {
        List<ShowProposal> filteredShowProposals = new ArrayList<>();

        for(ShowProposal proposal : findAll()) {
            if(proposal.isForCustomer(customerVAT) && proposal.isAccepted()) {
                filteredShowProposals.add(proposal);
            }
        }

        return filteredShowProposals;
    }

    @Override
    public Iterable<ShowProposal> findOpenProposalsByCustomer(String customerVAT) {
        List<ShowProposal> filteredShowProposals = new ArrayList<>();

        for(ShowProposal proposal : findAll()) {
            if(proposal.isForCustomer(customerVAT) && proposal.isOpened()) {
                filteredShowProposals.add(proposal);
            }
        }

        return filteredShowProposals;
    }
}
