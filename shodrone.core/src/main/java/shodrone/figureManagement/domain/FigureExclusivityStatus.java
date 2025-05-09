package shodrone.figureManagement.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;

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

    private Calendar startDate;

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

        if (startDate != null && endDate != null && !endDate.after(startDate)) {
            throw new IllegalArgumentException("Exclusivity period end date must be after start date");
        }

        if (startDate == null && endDate != null) {
            throw new IllegalArgumentException("If the start date is null, the end date should be null");
        }

        this.startDate = startDate;
        this.endDate = endDate;

    }

    /**
     * Returns the current status of the Figure.
     *
     * startDate == null is public.
     * startDate != null and endDate == null is always private.
     * startDate != null and endDate != null is private until endDate.
     *
     * @return "Public" or "Private"
     */
    private String getStatus(){
        if (startDate == null){
            return "Public";
        }
        else if (endDate == null){
            return "Private";
        } else {
            if (endDate.before(Calendar.getInstance())) return "Public";
            else return "Private";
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

    /**
     * Returns if its public or private as a string.
     *
     * @return the exclusivity status
     */
    @Override
    public String toString() {
        return getStatus();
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
