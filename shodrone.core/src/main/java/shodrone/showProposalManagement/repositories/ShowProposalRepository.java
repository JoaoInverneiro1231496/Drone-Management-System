package shodrone.showProposalManagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import shodrone.droneManagement.domain.DroneStatusEnum;
import shodrone.showProposalManagement.domain.ShowProposal;

public interface ShowProposalRepository extends DomainRepository<Long, ShowProposal> {
    Iterable<ShowProposal> findWithoutVideoByCustomer(String customerVAT);

    Iterable<ShowProposal> findShowByCustomerAndStatus(String customerVAT, String status);

    Iterable<ShowProposal> findTestedShowProposals();

    Iterable<ShowProposal> findTestedAndWithDocumentShowProposals();

    Iterable<ShowProposal> findScheduledShows(String string);
}
