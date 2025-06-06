package shodrone.showProposalManagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import shodrone.showProposalManagement.domain.ShowProposal;

public interface ShowProposalRepository extends DomainRepository<Long, ShowProposal> {
    Iterable<ShowProposal> findWithoutVideoByCustomer(String customerVAT);

    Iterable<ShowProposal> findShowByCustomer(String customerVAT);

    Iterable<ShowProposal> findOpenProposalsByCustomer(String customerVAT);
}
