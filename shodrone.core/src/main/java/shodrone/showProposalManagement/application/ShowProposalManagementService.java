package shodrone.showProposalManagement.application;

import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.domain.ShowProposalBuilder;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.templateManagement.domain.ShowProposalTemplate;

/**
 * Application service responsible for managing {@link ShowProposal} instances.
 */
public class ShowProposalManagementService {
    private final ShowProposalRepository proposalRepository;
    private final ShowProposalBuilder proposalBuilder;

    /**
     * Constructs the service with required dependencies.
     *
     * @param proposalBuilder    the builder used to construct {@code ShowProposal} instances
     * @param proposalRepository the repository used to persist show proposals
     */
    public ShowProposalManagementService(ShowProposalBuilder proposalBuilder, ShowProposalRepository proposalRepository) {
        this.proposalBuilder = proposalBuilder;
        this.proposalRepository = proposalRepository;
    }

    /**
     * Registers a new show proposal using the provided parameters.
     *
     * @param showRequest the associated {@link ShowRequest}
     * @param address     the address where the show is proposed
     * @param height      the height at which the show will occur
     * @param duration    the duration of the show in minutes
     * @param date        the date string (e.g., "01/06/2025")
     * @param time        the time string (e.g., "20:30")
     * @param droneQtd    the number of drones proposed
     * @param template    the selected {@link ShowProposalTemplate} for the show
     * @return the registered {@link ShowProposal} instance
     * @throws IllegalArgumentException if any parameter is null, invalid or violates domain rules
     */
    public ShowProposal registerProposal(ShowRequest showRequest, String address, int height, int duration,
                                         String date, String time, int droneQtd, ShowProposalTemplate template) {

        this.proposalBuilder.withShowRequest(showRequest).withPlace(address, height).withDuration(duration)
                            .withDate(date, time).withDroneQtd(droneQtd).withTemplate(template);
        ShowProposal proposal = this.proposalBuilder.build();
        return this.proposalRepository.save(proposal);
    }
}
