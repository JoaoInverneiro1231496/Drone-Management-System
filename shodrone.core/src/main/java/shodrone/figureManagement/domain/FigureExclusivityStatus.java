package shodrone.figureManagement.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

import java.util.Calendar;
import java.util.Objects;

@Embeddable
public class FigureExclusivityStatus implements ValueObject {

    /**
     *  startDate null, public
     *  startDate not null, endDate null, private (lifetime)
     *  startDate not null, endDate not null, private if endDate after current time,
     *  otherwise is public (the exclusivity period ended)
     *  */

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "exclusivity_start_date")
    private Calendar startDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "exclusivity_end_date")
    private Calendar endDate;

    /**
     * Constructs a {@code FigureExclusivityStatus} with the specified exclusivity period.
     *
     * @param startDate the date when the Figure was created; {@code null} if the Figure is public.
     * @param endDate the date when the exclusivity period ends; {@code null} indicates the exclusivity is lifetime.
     *
     * @throws IllegalArgumentException if either date is invalid or inconsistent.
     */

    protected FigureExclusivityStatus(Calendar startDate, Calendar endDate) {

        if (startDate != null && endDate != null && endDate.before(startDate)) {
            throw new IllegalArgumentException("Exclusivity period end date must be after start date");
        }

        if (startDate == null && endDate != null) {
            throw new IllegalArgumentException("If the start date is null, the end date should be null");
        }

        this.startDate = startDate;
        this.endDate = endDate;

    }

    /**
     * Returns if the Figure is public or not
     *
     * startDate == null is public.
     * startDate != null and endDate == null is always private.
     * startDate != null and endDate != null is private until endDate.
     *
     * @return "Public" or "Private"
     */
    public boolean isPublic(){
        if (this.startDate == null){
            return true;
        }
        else if (this.endDate == null){
            return false;
        } else {
            if (this.endDate.before(Calendar.getInstance())) return true;
            else return false;
        }

    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected FigureExclusivityStatus() {
        // for ORM only
    }

    /**
     * Static factory method to create a {@code FigureExclusivityStatus} instance.
     *
     * @param startDate the date when the Figure was created; {@code null} if the Figure is public.
     * @param endDate the date when the exclusivity period ends; {@code null} indicates the exclusivity is lifetime.
     *
     * @return a new {@code FigureExclusivityStatus} instance
     */
    public static FigureExclusivityStatus valueOf(Calendar startDate, Calendar endDate) {
        return new FigureExclusivityStatus(startDate, endDate);
    }



    public Calendar startDate(){
        return startDate;
    }

    public Calendar endDate(){
        return endDate;
    }

    /**
     * Returns if its public or private as a string.
     *
     * @return the exclusivity status
     */
    @Override
    public String toString() {
        if (isPublic()) return "Public";
        else return "Private";
    }

    /**
     * Determines equality based on the name string.
     *
     * @param o the object to compare
     * @return {@code true} if both objects have the same name value
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FigureExclusivityStatus)) return false;
        FigureExclusivityStatus that = (FigureExclusivityStatus) o;
        return this.startDate.equals(that.startDate) && this.endDate.equals(that.endDate);
    }

    /**
     * Returns a hash code based on both dates.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(startDate, endDate);
    }
}
