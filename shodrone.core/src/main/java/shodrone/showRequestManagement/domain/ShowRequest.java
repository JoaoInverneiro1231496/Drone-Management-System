package shodrone.showRequestManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;

/**
 * Represents a drone show request in the system.
 * <p>
 * A show request includes all necessary information for a drone show such as the location,
 * duration, number of drones required, date and time of the request, a file describing the show,
 * and the current status of the request.
 * </p>
 * <p>
 * This class is a JPA entity mapped to the {@code T_SHOWREQUEST} table.
 */
@Entity
@Table(
    name = "T_SHOWREQUEST"
)
public class ShowRequest implements AggregateRoot<Integer> {

    /**
     * Unique identifier for the show request (primary key).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The location and height at which the drone show is requested to occur.
     */
    @Embedded
    private ShowPlace place;

    /**
     * The duration of the drone show in minutes.
     */
    @Embedded
    private ShowDuration duration;

    /**
     * The current status of the request (e.g., pending, accepted, canceled).
     */
    @Enumerated(EnumType.STRING)
    private ShowRequestStatus status;

    /**
     * The date and time the show is requested to take place.
     */
    @Embedded
    private ShowDate requestDate;

    /**
     * The number of drones requested for the show.
     */
    @Embedded
    private ShowDroneQtd droneQtd;

    /**
     * A file that contains the description of the show request.
     */
    @Embedded
    private ShowRequestDescriptionFile descriptionFile;

    /**
     * The version field used for optimistic locking by JPA.
     */
    @Version
    private Long version;


    /**
     * Constructs a new {@code ShowRequest} with the specified parameters.
     * <p>
     * The status is initialized as {@code PENDING} by default.
     * </p>
     *
     * @param place the location of the show
     * @param duration the duration of the show
     * @param status the initial status of the request (usually set to {@code PENDING})
     * @param requestDate the date and time the show is requested
     * @param droneQtd the number of drones required
     * @param descriptionFile the file describing the show
     * @throws NullPointerException if any argument is null
     */
    public ShowRequest(ShowPlace place, ShowDuration duration, ShowRequestStatus status, ShowDate requestDate, ShowDroneQtd droneQtd, ShowRequestDescriptionFile descriptionFile) {
        Preconditions.noneNull(place, duration, status, requestDate, droneQtd, descriptionFile);

        this.place = place;
        this.duration = duration;
        this.status = ShowRequestStatus.PENDING;
        this.requestDate = requestDate;
        this.droneQtd = droneQtd;
        this.descriptionFile = descriptionFile;
    }

    /**
     * Protected no-arg constructor for JPA.
     */
    protected ShowRequest() {}

    /**
     * Compares this show request to another object to determine if they represent the same entity.
     *
     * @param other the object to compare with
     * @return {@code true} if the other object is a {@code ShowRequest} with the same identity
     */
    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    /**
     * Returns the identity of the show request as an {@code Integer}.
     *
     * @return the integer representation of the request's unique identifier
     */
    @Override
    public Integer identity() {
        return Math.toIntExact(this.id);
    }
}
