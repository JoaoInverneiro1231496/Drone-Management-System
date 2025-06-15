package shodrone.showProposalManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import org.springframework.data.util.Pair;
import shodrone.common.domain.ShowDroneQtd;
import shodrone.common.domain.ShowDuration;
import shodrone.common.domain.ShowPlace;
import shodrone.showRequestManagement.domain.ShowDate;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.templateManagement.domain.ShowProposalTemplate;

import java.util.*;

/**
 * Represents a show proposal in the system.
 * <p>
 * Proposals transition through various states such as OPEN, SENT, TESTING, ACCEPTED, DECLINED, and CLOSED.
 * </p>
 */
@Entity
@Table(
        name = "T_SHOWPROPOSAL"
)
public class ShowProposal implements AggregateRoot<Long> {

    /**
     * The unique identifier for the show proposal (auto-generated).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The location and height at which the drone show is proposed to occur.
     */
    @Embedded
    private ShowPlace place;

    /**
     * The coordinates at which the drone show is proposed to occur.
     */
    @Embedded
    private Coordinates coordinates;

    /**
     * The duration of the drone show in minutes.
     */
    @Embedded
    private ShowDuration duration;

    /**
     * The date and time the show is proposed to take place.
     */
    @Embedded
    private ShowDate date;

    /**
     * The number of drones proposed for the show.
     */
    @Embedded
    private ShowDroneQtd droneQtd;

    /**
     * The current status of the show proposal.
     */
    @Enumerated(EnumType.STRING)
    private ShowProposalStatus status;

    /**
     * The show proposal template used for formatting.
     */
    @ManyToOne
    @JoinColumn(name = "template_id", nullable = false)
    private ShowProposalTemplate template;

    /**
     * The request from which this proposal was created.
     */
    @ManyToOne
    @JoinColumn(name = "request_id", nullable = false)
    private ShowRequest showRequest;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "show_proposal_id", nullable = false)
    private Set<FigureEntry> figureEntries = new HashSet<>();;

    /**
     * The link to the simulation video of the drone show.
     */
    @Embedded
    private ShowProposalVideo video;


    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "model_entry_id")
    private List<DroneModelEntry> modelEntries = new ArrayList<>();


    @Embedded
    private ShowProposalDocument document;

    // TODO: Add remaining columns here

    /**
     * Version field for optimistic concurrency control.
     */
    @Version
    private Long version;


    /**
     * Constructs a new {@code ShowProposal} with the provided details.
     *
     * @param request  the associated show request
     * @param place    the proposed place of the show
     * @param duration the proposed duration
     * @param date     the proposed date and time
     * @param quantity the number of drones
     * @param template the proposal template
     * @throws IllegalArgumentException if any parameter is null
     */
    public ShowProposal(ShowRequest request, ShowPlace place, Coordinates coordinates, ShowDuration duration,
                        ShowDate date, ShowDroneQtd quantity, ShowProposalTemplate template) {
        Preconditions.noneNull(request, place, coordinates, duration, date, quantity, template);
        this.showRequest = request;
        this.place = place;
        this.coordinates = coordinates;
        this.duration = duration;
        this.date = date;
        this.droneQtd = quantity;
        this.template = template;
        this.status = ShowProposalStatus.OPEN;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected ShowProposal() {
        // for ORM only
    }

    /**
     * Retrieves the proposal's show request.
     *
     * @return the show request.
     */

    public ShowRequest showRequest() {
        return this.showRequest;
    }

    /**
     * Retrieves the string representation of the proposal's address.
     *
     * @return the address
     */
    public String address() {
        return this.showRequest.getPlace().getAddress().toString();
    }

    /**
     * Retrieves the string representation of the proposal's gps coordinates.
     *
     * @return the coordinates
     */
    public String coordinates() { return this.coordinates.toString();}

    /**
     * Retrieves the height in meters at which the show will take place.
     *
     * @return the height
     */
    public int height() {
        return this.place.getHeight();
    }

    /**
     * Retrieves the duration of the show in minutes.
     *
     * @return the duration
     */
    public int duration() {
        return this.duration.value();
    }

    /**
     * Retrieves the proposed date as a string.
     *
     * @return the date string
     */
    public String date() {
        return this.date.dateToString();
    }

    /**
     * Retrieves the proposed time of day as a string.
     *
     * @return the time string
     */
    public String time() {
        return this.date.timeToString();
    }

    /**
     * Retrieves the number of drones proposed.
     *
     * @return the drone quantity
     */
    public int droneQtd() {
        return this.droneQtd.value();
    }

    /**
     * Retrieves the string representation of the proposal status.
     *
     * @return the status string
     */
    public String status() {
        return this.status.toString();
    }

    /**
     * Retrieves the name of the proposal template.
     *
     * @return the template name
     */
    public String templateName() {
        return this.template.name().toString();
    }

    /**
     * Retrieves the file name of the template format.
     *
     * @return the file name
     */
    public String templateFileName() {
        return this.template.format().toString();
    }

    /**
     * Returns the simulation video link, if present.
     *
     * @return the video link
     * @throws IllegalArgumentException if the video is {@code null}
     */
    public String video() {
        Preconditions.ensure(this.video != null, "Link to simulation video is not present");
        return this.video.toString();
    }

    /**
     * Returns a list of associated drone models with their respective quantities
     *
     * @return a list of {@link Pair}, where each pair contains a drone´s model (string)
     *         and its quantoty (integer)
     * @throws IllegalStateException if {@code modelEntries} is empty or null
     */
    public List<Pair<String, Integer>> models() {
        Preconditions.nonEmpty(this.modelEntries, "There are no Drone Models associated with the Show Proposal");

        // Get all the drone models into a list
        List<Pair<String, Integer>> list = new ArrayList<>();
        for(DroneModelEntry entry : this.modelEntries) {
            list.add(Pair.of(entry.droneModel(), entry.quantity()));
        }
        return list;
    }

    /**
     * Returns a list of associated drone models without their respective quantities
     *
     * @return a list of {@link String} values of the drone models
     *
     * @throws IllegalStateException if {@code modelEntries} is empty or null
     */
    public List<String> modelsWithoutQuantities() {
        Preconditions.nonEmpty(this.modelEntries, "There are no Drone Models associated with the Show Proposal");

        List<String> list = new ArrayList<>();
        for(DroneModelEntry entry : this.modelEntries) {
            list.add(entry.droneModel());
        }
        return list;
    }

    public DroneModelEntry getDroneModelEntry(String droneModel) {
        Preconditions.nonEmpty(this.modelEntries, "There are no Drone Models associated with the Show Proposal");
        for(DroneModelEntry entry : this.modelEntries) {
            if(entry.droneModel().equals(droneModel)) return entry;
        }
        return null;
    }

    /**
     * Gets a list of all figures associated with this show proposal, sorted by their position.
     *
     * @return A sorted list of {@link Pair}, where each pair contains a figure's position (integer)
     *         and its description (string).
     * @throws IllegalStateException if {@code figureEntries} is empty or null
     */
    public List<Pair<Integer, String>> figures() {
        Preconditions.nonEmpty(this.figureEntries, "There are no Figures associated with the Show Proposal" );

        // Get all the figures into a list
        List<Pair<Integer, String>> list = new ArrayList<>();
        for(FigureEntry entry : this.figureEntries) {
            list.add(Pair.of(entry.figurePosition(), entry.figure()));
        }
        list.sort(Comparator.comparing(Pair::getFirst));
        return list;
    }

    /**
     * Returns the total quantity of drones across all drone model entries in the proposal.
     *
     * @return the total number of drones included in all model entries
     */
    public int totalDroneModelQuantity() {
        return modelEntries.stream().mapToInt(DroneModelEntry::quantity).sum();
    }


    public String document() {return this.document.toString();}

    /**
     * Marks the proposal as being tested.
     *
     * @throws IllegalStateException if the proposal is not in the OPEN state
     */
    public void test() {
        if (!status.isOpen()) throw new IllegalStateException("Only open proposals can be tested.");
        if(!hasModels() || !hasFigures()) throw new IllegalStateException("Only proposals with drone models and figures associated can be tested.");

        this.status = ShowProposalStatus.TESTED;
    }

    public boolean isCompleted() {
        return (hasVideo() && hasModels() && hasFigures());
    }

    public boolean hasModels() {
        return !modelEntries.isEmpty();
    }

    public boolean hasFigures() {
        return !figureEntries.isEmpty();
    }

    public boolean hasDocument() {
        return document != null;
    }

    /**
     * Marks the proposal as sent to the customer.
     *
     * @throws IllegalStateException if the proposal is not in the TESTED state
     */
    public void send() {
        if (!status.isTested()) throw new IllegalStateException("Only tested proposals can be sent.");
        if (document == null) throw new IllegalStateException("Only proposals with generated document can be sent.");
        this.status = ShowProposalStatus.SENT;
    }

    /**
     * Marks the proposal as being accepted.
     *
     * @throws IllegalStateException if the proposal is not in the SENT state
     */
    public void accept() {
        if (!status.isSent()) throw new IllegalStateException("Only sent proposals can be accepted.");
        this.status = ShowProposalStatus.ACCEPTED;
    }

    /**
     * Marks the proposal as being scheduled.
     *
     * @throws IllegalStateException if the proposal is not in the ACCEPTED state
     */
    public void schedule() {
        if (!status.isAccepted()) throw new IllegalStateException("Only accepted proposals can be scheduled.");
        this.status = ShowProposalStatus.SCHEDULED;
    }

    /**
     * Marks the proposal as being declined.
     *
     * @throws IllegalStateException if the proposal is not in the SENT state
     */
    public void decline() {
        if (!status.isSent()) throw new IllegalStateException("Only sent proposals can be declined.");
        this.status = ShowProposalStatus.DECLINED;
    }

    /**
     * Marks the proposal as being closed.
     *
     * @throws IllegalStateException if the proposal is in the SENT state
     */
    public void close() {
        if (status.isSent()) throw new IllegalStateException("Cannot close a sent proposal.");
        this.status = ShowProposalStatus.CLOSED;
    }

    /**
     * Checks if the proposal contains an identical figure entry adjacent to the specified entry.
     *
     * @param entry the {@link FigureEntry} to check against adjacent entries
     * @return {@code true} if an identical figure entry exists next to the specified entry,
     *         {@code false} otherwise
     */
    public boolean checkIdenticalAdjacent(FigureEntry entry) {
        return figureEntries.stream()
                .anyMatch(adjEntry -> adjEntry.figure().equals(entry.figure()) &&
                        adjEntry.figurePosition() == entry.figurePosition() - 1);
    }

    /**
     * Adds a new {@link FigureEntry} to the proposal.
     *
     * @param entry the figure entry to add
     * @throws NullPointerException if the {@code entry} is {@code null}
     * @throws IllegalArgumentException if adding the entry would result in consecutive identical figures
     */
    public void addFigureEntry(FigureEntry entry) {
        Preconditions.nonNull(entry, "Figure entry cannot be null");
        if(!this.figureEntries.isEmpty()) {
            Preconditions.ensure(!checkIdenticalAdjacent(entry), "The same figure cannot be added consecutively");
        }
        this.figureEntries.add(entry);
    }

    /**
     * Adds a simulation video link to the show proposal.
     *
     * @param video the {@code ShowProposalVideo} object representing the simulation video link
     * @throws IllegalArgumentException if the video isn't {@code null},
     *                                  if a video has already been added,
     *                                  or if the proposal status is not {@code OPEN} or {@code TESTED}
     */
    public void addVideo(ShowProposalVideo video) {
        Preconditions.nonNull(video, "Link to simulation video cannot be null");
        Preconditions.ensure(this.video == null, "Link to simulation video already exists");
        Preconditions.ensure(status.isOpen() || status.isTested(), "Only open or tested proposal can add a video");
        this.video = video;
    }

    public void addDocument(ShowProposalDocument documentfileName){
        Preconditions.ensure(status.isTested(), "Only tested proposals can be added a document");
        Preconditions.ensure(hasVideo(), "Only completed proposals can be added a document. Video not found!");
        this.document = documentfileName;
    }

    /**
     * Checks if this show proposal is associated with a customer identified by the given VAT number.
     *
     * @param customerVAT the VAT number to check
     * @return {@code true} if the associated customer has the given VAT number, {@code false} otherwise
     * @throws IllegalArgumentException if {@code vatNumber} is {@code null} or empty
     */
    public boolean isForCustomer(String customerVAT) {
        Preconditions.nonEmpty(customerVAT, "VAT number cannot be null or empty");
        return this.showRequest.getCustomer().identity().toString().equals(customerVAT);
    }

    /**
     * Adds a {@link DroneModelEntry} to the show proposal if it meets the business constraints.
     *
     * @param modelEntry the {@code DroneModelEntry} to be added (must not be null)
     * @return {@code true} if the entry was successfully added to the proposal; {@code false} otherwise
     * @throws NullPointerException if {@code modelEntry} is {@code null}
     * @throws IllegalStateException if the proposal is not in an open state
     * @throws IllegalArgumentException if adding the entry exceeds the allowed total drone quantity for the proposal
     */
    public boolean addDroneModelEntry(DroneModelEntry modelEntry) {
        Preconditions.nonNull(modelEntry, "DroneModelEntry cannot be null");
        Preconditions.ensure(status.isOpen(), "Only open proposals can add drone models");

        //Checks if the current quantity of drones exceeds the quantity specified by the proposal
        int totalDroneModelQuantity = totalDroneModelQuantity() + modelEntry.quantity();
        if (totalDroneModelQuantity > droneQtd()) {
            throw new IllegalArgumentException("Adding this Drone Model entry exceeds the total drone quantity for the proposal.");
        }

        return this.modelEntries.add(modelEntry);
    }

    /**
     * Gets the position of the last figure in the proposal.
     *
     * @return the position (index) of the last figure in the proposal
     */
    public int lastFigurePosition() {
        return this.figureEntries.size() - 1;
    }

    /**
     * Checks if the show proposal has simulation video.
     *
     * @return {@code true} if a video is set, {@code false} otherwise
     */
    public boolean hasVideo() {
        return this.video != null;
    }

    /**
     * Checks if the show proposal is accepted.
     *
     * @return {@code true} if the proposal was accepted, {@code false} otherwise
     */
    public boolean isAccepted() {
        return this.status.isAccepted();
    }

    /**
     * Checks if the show proposal is open.
     *
     * @return {@code true} if the proposal was opened, {@code false} otherwise
     */
    public boolean isOpened() {
        return this.status.isOpen();
    }

    /**
     * Checks if the show proposal is scheduled.
     *
     * @return {@code true} if the proposal was scheduled, {@code false} otherwise
     */
    public boolean isScheduled() {
        return this.status.isScheduled();
    }

    /**
     * Compares this proposal to another domain object by identity.
     *
     * @param other the object to compare
     * @return {@code true} if the objects have the same identity
     */
    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    /**
     * Returns the identity (primary key) of this proposal.
     *
     * @return the ID of the proposal
     */
    @Override
    public Long identity() {
        return this.id;
    }

}
