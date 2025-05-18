package shodrone.showRequestManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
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

    @ManyToOne
    private ShodroneUser shodroneUser;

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

    public Customer getCustomer() {
        return customer;
    }

    public ShowPlace getPlace() {return this.place;}

    public ShowDuration getDuration() {return this.duration;}

    public ShowRequestStatus getStatus() {return this.status;}

    public ShowDate getRequestDate() {return requestDate;}

    public ShowRequestHistory getHistory() {return this.historyList.get(historyList.size() - 1);}

    public List<ShowRequestHistory> getHistoryList() {return historyList;}

    public ShowDroneQtd getDroneQtd() {return droneQtd;}

    public ShowRequestDescriptionFile getDescriptionFile() {return descriptionFile;}

    public ShodroneUser getShodroneUser() {return shodroneUser;}

    public void changeDate(ShowDate newDate) {
        if(this.status == ShowRequestStatus.ACCEPTED) {
            throw new IllegalArgumentException("Show Request already accepted");
        }

        this.requestDate = newDate;
    }

    public void changeDuration(ShowDuration newDuration) {
        if(this.status == ShowRequestStatus.ACCEPTED) {
            throw new IllegalArgumentException("Show Request already accepted");
        }

        this.duration = newDuration;
    }

    public void changePlace(ShowPlace newPlace) {
        if(this.status == ShowRequestStatus.ACCEPTED) {
            throw new IllegalArgumentException("Show Request already accepted");
        }

        this.place = newPlace;
    }

    public void changeDroneQtd(ShowDroneQtd newDroneQtd) {
        if(this.status == ShowRequestStatus.ACCEPTED) {
            throw new IllegalArgumentException("Show Request already accepted");
        }

        this.droneQtd = newDroneQtd;
    }

    public void changeDescriptionFile(ShowRequestDescriptionFile newDescriptionFile) {
        if(this.status == ShowRequestStatus.ACCEPTED) {
            throw new IllegalArgumentException("Show Request already accepted");
        }

        this.descriptionFile = newDescriptionFile;
    }

    public void addHistoryEntry(String message) {
        historyList.add(ShowRequestHistory.edited(message));
    }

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
