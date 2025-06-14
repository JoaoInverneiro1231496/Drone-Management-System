package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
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
    public Iterable<ShowProposal> findShowByCustomerAndStatus(String customerVAT, String status) {
        List<ShowProposal> filteredShowProposals = new ArrayList<>();

        for(ShowProposal proposal : findAll()) {
            if(proposal.isForCustomer(customerVAT) && proposal.status().toUpperCase().equals(status)) {
                filteredShowProposals.add(proposal);
            }
        }

        return filteredShowProposals;
    }

    @Override
    public Iterable<ShowProposal> findTestedShowProposals() {
        List<ShowProposal> testedProposals = new ArrayList<>();

        for (ShowProposal proposal : findAll()) {
            if (proposal.status().equalsIgnoreCase("TESTED")) {
                testedProposals.add(proposal);
            }
        }

        return testedProposals;
    }

    @Override
    public Iterable<ShowProposal> findTestedAndWithDocumentShowProposals() {
        List<ShowProposal> testedWithDocument = new ArrayList<>();

        for (ShowProposal proposal : findAll()) {
            if (proposal.status().equalsIgnoreCase("TESTED") && proposal.hasDocument()) {
                testedWithDocument.add(proposal);
            }
        }

        return testedWithDocument;
    }

    @Override
    public Iterable<ShowProposal> findScheduledShows(String string) {
        List<ShowProposal> scheduledShows = new ArrayList<>();
        LocalDate today = LocalDate.now();
        LocalTime nowTime = LocalTime.now();

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        for (ShowProposal proposal : findAll()) {
            if (proposal.status().equalsIgnoreCase("SCHEDULED")) {
                try {
                    LocalDate proposalDate = LocalDate.parse(proposal.date(), dateFormatter);
                    LocalTime proposalTime = LocalTime.parse(proposal.time(), timeFormatter);

                    if (proposalDate.isAfter(today) ||
                            (proposalDate.isEqual(today) && !proposalTime.isBefore(nowTime))) {
                        scheduledShows.add(proposal);
                    }

                } catch (DateTimeParseException e) {
                }
            }
        }

        return scheduledShows;
    }
}
