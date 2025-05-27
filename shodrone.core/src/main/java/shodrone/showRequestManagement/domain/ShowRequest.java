package shodrone.showRequestManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.common.domain.ShowDroneQtd;
import shodrone.common.domain.ShowDuration;
import shodrone.common.domain.ShowPlace;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.userManagement.domain.ShodroneUser;

import java.util.ArrayList;
import java.util.List;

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
public class ShowRequest implements AggregateRoot<Long> {

    /**
     * Unique identifier for the show request (primary key).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Identifies the customer associated with the show request.
     */
    @ManyToOne
    @JoinColumns({
            @JoinColumn(name = "customer_vat_number", referencedColumnName = "vat_number")
    })
    private Customer customer;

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
     * The membership of a customer.
     */
    @Enumerated(EnumType.STRING)
    private CustomerMembership customerMembership;

    /** System user who created or is managing this show request. */
    @ManyToOne
    private ShodroneUser shodroneUser;

    /** Historical records of changes or updates to the show request. */
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "showRequest_id")
    private List<ShowRequestHistory> historyList = new ArrayList<>();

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
     * @param customer the customer associated with the show request
     * @param place the location of the show
     * @param duration the duration of the show
     * @param requestDate the date and time the show is requested
     * @param droneQtd the number of drones required
     * @param descriptionFile the file describing the show
     * @param customerMembership the membership of the customer
     * @throws NullPointerException if any argument is null
     */
    public ShowRequest(Customer customer, ShowPlace place, ShowDuration duration, ShowDate requestDate, ShowDroneQtd droneQtd, ShowRequestDescriptionFile descriptionFile, CustomerMembership customerMembership, ShodroneUser shodroneUser) {
        Preconditions.noneNull(place, duration, requestDate, droneQtd, descriptionFile);

        this.customer = customer;
        this.place = place;
        this.duration = duration;
        this.status = ShowRequestStatus.PENDING;
        this.requestDate = requestDate;
        this.droneQtd = droneQtd;
        this.descriptionFile = descriptionFile;
        this.customerMembership = customerMembership;
        this.shodroneUser = shodroneUser;

        this.historyList.add(ShowRequestHistory.created());
    }

    /**
     * Protected no-arg constructor for JPA.
     */
    protected ShowRequest() {}

    /** @return the customer associated with this request */
    public Customer getCustomer() {return customer;}

    /** @return the location of the show */
    public ShowPlace getPlace() {return this.place;}

    /** @return the duration of the show */
    public ShowDuration getDuration() {return this.duration;}

    /** @return the current status of the show request */
    public ShowRequestStatus getStatus() {return this.status;}

    /** @return the date of the requested show */
    public ShowDate getRequestDate() {return requestDate;}

    /** @return the latest history entry */
    public ShowRequestHistory getHistory() {return this.historyList.get(historyList.size() - 1);}

    /** @return the full history list */
    public List<ShowRequestHistory> getHistoryList() {return historyList;}

    /** @return the quantity of drones requested */
    public ShowDroneQtd getDroneQtd() {return droneQtd;}

    /** @return the file describing the show */
    public ShowRequestDescriptionFile getDescriptionFile() {return descriptionFile;}

    /** @return the user managing the request */
    public ShodroneUser getShodroneUser() {return shodroneUser;}

    /**
     * Changes the requested date, if the request has not been accepted.
     *
     * @param newDate the new requested date
     * @throws IllegalArgumentException if the request is already accepted
     */
    public void changeDate(ShowDate newDate) {
        if(this.status == ShowRequestStatus.ACCEPTED) {
            throw new IllegalArgumentException("Show Request already accepted");
        }

        this.requestDate = newDate;
    }

    /**
     * Changes the duration of the show, if the request has not been accepted.
     *
     * @param newDuration the new duration
     * @throws IllegalArgumentException if the request is already accepted
     */
    public void changeDuration(ShowDuration newDuration) {
        if(this.status == ShowRequestStatus.ACCEPTED) {
            throw new IllegalArgumentException("Show Request already accepted");
        }

        this.duration = newDuration;
    }

    /**
     * Changes the location of the show, if the request has not been accepted.
     *
     * @param newPlace the new location
     * @throws IllegalArgumentException if the request is already accepted
     */
    public void changePlace(ShowPlace newPlace) {
        if(this.status == ShowRequestStatus.ACCEPTED) {
            throw new IllegalArgumentException("Show Request already accepted");
        }

        this.place = newPlace;
    }

    /**
     * Changes the number of drones requested, if the request has not been accepted.
     *
     * @param newDroneQtd the new drone quantity
     * @throws IllegalArgumentException if the request is already accepted
     */
    public void changeDroneQtd(ShowDroneQtd newDroneQtd) {
        if(this.status == ShowRequestStatus.ACCEPTED) {
            throw new IllegalArgumentException("Show Request already accepted");
        }

        this.droneQtd = newDroneQtd;
    }

    /**
     * Changes the show description file, if the request has not been accepted.
     *
     * @param newDescriptionFile the new file
     * @throws IllegalArgumentException if the request is already accepted
     */
    public void changeDescriptionFile(ShowRequestDescriptionFile newDescriptionFile) {
        if(this.status == ShowRequestStatus.ACCEPTED) {
            throw new IllegalArgumentException("Show Request already accepted");
        }

        this.descriptionFile = newDescriptionFile;
    }

    /**
     * Adds an entry to the history list indicating a modification to the show request.
     *
     * @param message a description of the change made
     */
    public void addHistoryEntry(String message) {
        historyList.add(ShowRequestHistory.edited(message));
    }

    /**
     * Sets the status of the show request to {@code ACCEPTED}.
     */
    public void changeStatusToAccepted() {
        this.status = ShowRequestStatus.ACCEPTED;
    }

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
     * Returns the identity of the show request as an {@code Long}.
     *
     * @return the Long representation of the request's unique identifier
     */
    @Override
    public Long identity() {
        return this.id;
    }
}
