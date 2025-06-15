package shodrone.showProposalManagement.application;

import org.springframework.data.util.Pair;
import shodrone.customerManagement.domain.Customer;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.figureManagement.domain.Figure;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showProposalManagement.domain.DroneModelEntry;
import shodrone.showProposalManagement.domain.*;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.showProposalPluginManagement.application.ShowProposalPluginService;
import shodrone.showProposalPluginManagement.domain.ShowProposalPlugin;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.templateManagement.domain.ShowProposalTemplate;

import java.util.*;
import java.util.Optional;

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
    public ShowProposal registerProposal(ShowRequest showRequest, String address, int height, String coordinates, int duration,
                                         String date, String time, int droneQtd, ShowProposalTemplate template) {

        this.proposalBuilder.withShowRequest(showRequest).withPlace(address, height).withCoordinates(coordinates).withDuration(duration)
                            .withDate(date, time).withDroneQtd(droneQtd).withTemplate(template);
        ShowProposal proposal = this.proposalBuilder.build();
        return this.proposalRepository.save(proposal);
    }


    /**
     * Retrieves all proposals registered in the system.
     *
     * @return an iterable of {@link ShowProposal} instances.
     */
    public Iterable<ShowProposal> allProposals() {
        return proposalRepository.findAll();
    }

    /**
     * Retrieves all proposals made by the given customer that do not have an associated simulation video.
     *
     * @param customer the customer whose proposals are queried
     * @return an iterable of {@link ShowProposal} instances without video links
     */
    public Iterable<ShowProposal> showProposalsWithoutVideo(Customer customer) {
        return proposalRepository.findWithoutVideoByCustomer(customer.identity().toString());
    }


    public Iterable<ShowProposal> getTestedShowProposals() {
        return proposalRepository.findTestedShowProposals();
    }

    /**
     * Adds a {@link Figure} instance to the specified {@link ShowProposal}.
     *
     * @param proposal the {@link ShowProposal} to which the figures will be added
     * @param figure  the {@link Figure} instance to add
     * @return the updated {@link ShowProposal} with the figure added
     * @throws IllegalArgumentException if the proposal is {@code null} or the figure is {@code null}
     */
    public ShowProposal addFigureToProposal(ShowProposal proposal, Figure figure, Map<String, List<String>> modelTypeMap, List<String> droneTypes) {
            List<DroneTypeModel> droneTypeModels = getDroneTypeModels(proposal, modelTypeMap);
            FigureEntry entry = FigureEntryFactory.makeFigureEntry(figure, proposal.lastFigurePosition() + 1, droneTypeModels);

            if(validateFigureCompatibility(proposal, droneTypes)) {
                proposal.addFigureEntry(entry);
                proposal = this.proposalRepository.save(proposal);
            } else throw new IllegalArgumentException("The figure is incompatible with the proposal's drone model inventory.");

        return proposal;
    }

    public boolean validateFigureCompatibility(ShowProposal proposal, List<String> droneTypes) {
        return droneTypes.size() >= proposal.models().size();
    }

    public List<DroneTypeModel> getDroneTypeModels(ShowProposal proposal, Map<String, List<String>> modelTypeMap) {
        List<DroneTypeModel> droneTypeModels = new ArrayList<>();
        modelTypeMap.forEach((k, vList) -> {
            vList.forEach(v -> {
                DroneTypeModel droneTypeModel = DroneTypeModelFactory.makeDroneTypeModel(proposal.getDroneModelEntry(k), v);
                droneTypeModels.add(droneTypeModel);
            });
        });
        return droneTypeModels;
    }

    /**
     * Adds a simulation video link to the specified show proposal.
     *
     * @param proposal the proposal to which the video will be attached
     * @param video    the URL string representing the simulation video
     * @return the updated {@link ShowProposal} with the video added
     * @throws IllegalArgumentException if the video is {@code null}, invalid, already set, or the proposal is in an invalid state
     */
    public ShowProposal addVideo(ShowProposal proposal, String video) {
        proposal.addVideo(ShowProposalVideo.valueOf(video));
        return this.proposalRepository.save(proposal);
    }

    public ShowProposal addDocument(ShowProposal proposal, String documentFileName) {
        proposal.addDocument(ShowProposalDocument.valueOf(documentFileName));
        return this.proposalRepository.save(proposal);
    }

    /**
     * Retrieves all shows made by the given customer.
     *
     * @param customer the customer whose shows are queried
     * @return an iterable of {@link ShowProposal} instances of shows
     */
    public Iterable<ShowProposal> shows(Customer customer) {
        return proposalRepository.findShowByCustomerAndStatus(customer.identity().toString(), "SCHEDULED");
    }

    public Iterable<ShowProposal> sentShows(Customer customer) {
        return proposalRepository.findShowByCustomerAndStatus(customer.identity().toString(), "SENT");
    }

    /**
     * Retrieves only scheduled shows (to be done) made by the given customer.
     *
     * @param customer the customer whose shows are queried
     * @return an iterable of {@link ShowProposal} instances of shows
     */
    public Iterable<ShowProposal> scheduledShows(Customer customer) {
        return proposalRepository.findScheduledShows(customer.identity().toString());
    }

    /**
     * Retrieves all proposals with status open made by the given customer.
     *
     * @param customer the customer whose shows are queried
     * @return an iterable of {@link ShowProposal} instances of shows
     */
    public Iterable<ShowProposal> proposalsByCustomerAndStatus(Customer customer, String status) {
        return proposalRepository.findShowByCustomerAndStatus(customer.identity().toString(), status);
    }

    /**
     * This method creates a {@link DroneModelEntry} using the specified drone model and quantity,
     * adds it to the proposal, and persists the updated proposal in the repository.
     *
     * @param proposal   the proposal to which the drone model entry will be added; must not be null
     * @param droneModel the drone model to add; must not be null
     * @param droneQtd   the quantity of drones of the specified model to add; must be greater than 0
     * @return the updated and saved {@link ShowProposal} containing the new drone model entry
     * @throws IllegalArgumentException if the proposal or drone model is null, or if the quantity is not positive
     */
    public ShowProposal addDroneToProposal(ShowProposal proposal, DroneModel droneModel, int droneQtd) {
        proposal.addDroneModelEntry(DroneModelEntry.valueOf(droneModel, droneQtd));
        return this.proposalRepository.save(proposal);
    }

    /**
     * Accepts the given {@link ShowProposal} by updating its status and persisting the change.
     * <p>
     * The proposal must be in a state that allows acceptance (typically {@code SENT} status).
     * The proposal is updated internally and saved to the repository.
     * </p>
     *
     * @param proposal the {@link ShowProposal} to accept
     * @return the updated and persisted {@link ShowProposal}
     * @throws IllegalStateException if the proposal cannot be accepted (e.g., invalid status transition)
     * @throws IllegalArgumentException if the {@code proposal} argument is {@code null}
     */
    public ShowProposal acceptProposal(ShowProposal proposal) {
        proposal.accept();
        return this.proposalRepository.save(proposal);
    }

    public void acceptProposal(Long showProposalId) {
        Optional<ShowProposal> proposalOpt = proposalRepository.ofIdentity(showProposalId);

        if (proposalOpt.isEmpty()) {
            throw new IllegalArgumentException("ShowProposal not found");
        }
        ShowProposal proposal = proposalOpt.get();

        acceptProposal(proposal);
    }

    public ShowProposal declineProposal(ShowProposal proposal) {
        proposal.decline();
        return this.proposalRepository.save(proposal);
    }

    public void declineProposal(Long showProposalId) {
        Optional<ShowProposal> proposalOpt = proposalRepository.ofIdentity(showProposalId);

        if (proposalOpt.isEmpty()) {
            throw new IllegalArgumentException("ShowProposal not found");
        }
        ShowProposal proposal = proposalOpt.get();

        declineProposal(proposal);
    }

    /**
     * Schedule the given {@link ShowProposal} by updating its status and persisting the change.
     * <p>
     * The proposal must be in a state that allows it to be scheduled (typically {@code ACCEPTED} status).
     * The proposal is updated internally and saved to the repository.
     * </p>
     *
     * @param proposal the {@link ShowProposal} to schedule
     * @return the updated and persisted {@link ShowProposal}
     * @throws IllegalStateException if the proposal cannot be scheduled (e.g., invalid status transition)
     * @throws IllegalArgumentException if the {@code proposal} argument is {@code null}
     */
    public ShowProposal scheduleProposal(ShowProposal proposal) {
        proposal.schedule();
        return this.proposalRepository.save(proposal);
    }

    public String generateShowProposalDocument(ShowProposal proposal) {

        if(proposal.isCompleted()){
            ShowProposalPluginService showProposalPluginService = new ShowProposalPluginService(null);
            String generatedDocument = showProposalPluginService.generateDocument(proposal);
            if(showProposalPluginService.runPlugin(generatedDocument, proposal)){
                return generatedDocument;
            }
        }

        return null;

    }

    public void send(ShowProposal proposal) {
        proposal.send();
        this.proposalRepository.save(proposal);
    }

    public Iterable<ShowProposal> getTestedAndWithDocumentShowProposals() {
        return proposalRepository.findTestedAndWithDocumentShowProposals();
    }

    public String getDocumentByProposalId(Long showProposalId) {

        Optional<ShowProposal> proposalOpt = proposalRepository.ofIdentity(showProposalId);
        if (proposalOpt.isEmpty()) {
            throw new IllegalArgumentException("ShowProposal not found");
        }
        ShowProposal proposal = proposalOpt.get();

        return proposal.document();
    }

    public List<Pair<Integer, String>> getShowFigures(ShowProposal proposal) {
        return proposal.figures();
    }
}
