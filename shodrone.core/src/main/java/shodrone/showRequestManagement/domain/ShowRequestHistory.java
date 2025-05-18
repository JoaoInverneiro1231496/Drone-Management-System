package shodrone.showRequestManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Objects;

/**
 * Represents a historical record related to a {@link ShowRequest}, such as creation or modification events.
 * <p>
 * Each history entry contains a textual description and the date/time when the event occurred.
 * This can be used for auditing or user-facing logs showing the lifecycle of a show request.
 * </p>
 */
@Entity
@Table(
        name = "T_SHOWREQUESTHISTORY"
)
public class ShowRequestHistory implements AggregateRoot<Long> {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String description;
    @Column
    private Calendar date;

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");



    /**
     * Constructs a new history entry with a specific description and timestamp.
     *
     * @param description a non-empty string describing the event
     * @param date        the date and time the event occurred
     * @throws IllegalArgumentException if the description is empty or the date is null
     */
    public ShowRequestHistory(String description, Calendar date) {
        Preconditions.nonEmpty(description);
        Preconditions.nonNull(date);

        this.description = description;
        this.date = date;

        System.out.println(description+ "at " + dateFormat.format(date.getTime()));
    }

    /**
     * Protected no-args constructor for JPA.
     */
    protected ShowRequestHistory() {}

    /**
     * Returns the description of the historical event.
     *
     * @return a textual description of the event
     */
    public String getDescription() {return this.description;}

    /**
     * Returns the date of the historical event.
     *
     * @return the date and time the event occurred
     */
    public Calendar getDate() {return this.date;}

    /**
     * Returns the event date formatted as "dd/MM/yyyy".
     *
     * @return the formatted date string
     */
    public String formattedDate(){
        return dateFormat.format(date.getTime());
    }

    /**
     * Factory method to create a history record for the creation of a show request.
     *
     * @return a new {@code ShowRequestHistory} instance indicating creation
     */
    public static ShowRequestHistory created(){
        return new ShowRequestHistory("Show Request created ",Calendar.getInstance());
    }

    /**
     * Factory method to create a history record for an edit action on a show request.
     *
     * @param editDetails the description of what was edited
     * @return a new {@code ShowRequestHistory} instance indicating an edit
     */
    public static ShowRequestHistory edited(String editDetails){
        return new ShowRequestHistory("Show Request edited: " + editDetails,Calendar.getInstance());
    }

    /**
     * Formats the internal date to a string in "dd/MM/yyyy" format.
     *
     * @return the formatted date string
     */
    public String dateToString(){
        return dateFormat.format(date.getTime());
    }

    /**
     * Returns a string representation of the history entry.
     *
     * @return a formatted string containing description and date
     */
    @Override
    public String toString() {
        return "ShowRequestHistory{" + description + '\'' +
                ", date=" + dateToString() +
                '}';
    }

    /**
     * Compares this object to another for equality.
     * Two {@code ShowRequestHistory} objects are considered equal if their description and date match.
     *
     * @param obj the object to compare with
     * @return {@code true} if the objects are equal, otherwise {@code false}
     */
    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(!(obj instanceof ShowRequestHistory)) return false;
        ShowRequestHistory other = (ShowRequestHistory) obj;
        return this.description.equals(other.description) && this.date.equals(other.date);
    }

    /**
     * Computes the hash code for this history record based on its description and date.
     *
     * @return the hash code value
     */
    @Override
    public int hashCode() {
        return Objects.hash(description, date);
    }

    /**
     * Checks if this history entry is the same as another domain entity.
     *
     * @param other the object to compare
     * @return {@code true} if they represent the same entity
     */
    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    /**
     * Returns the identity of this history entry.
     *
     * @return the unique identifier of this entry
     */
    @Override
    public Long identity() {
        return this.id;
    }
}
