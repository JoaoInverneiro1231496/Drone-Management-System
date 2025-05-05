package shodrone.showRequestManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

/**
 * A value object representing the duration of a show in minutes.
 * <p>
 * The valid duration range is between 1 and 59 minutes (inclusive).
 * </p>
 *
 * <p>
 * This class is an embeddable JPA component and implements the {@link ValueObject} interface
 * from the EAPLI framework, meaning it is immutable and compared by value.
 * </p>
 */
@Embeddable
public class ShowDuration implements ValueObject {
    private static final long serialVersionUID = 1L;

    @Column (name = "minute/s")
    private int minute;

    /**
     * Constructs a new {@code ShowDuration} with the given number of minutes.
     *
     * @param minutes the duration of the show in minutes
     * @throws NullPointerException if {@code minutes} is null
     * @throws IllegalArgumentException if {@code minutes} is not between 1 and 59 (inclusive)
     */
    protected ShowDuration(int minutes) {
        Preconditions.nonNull(minutes, "The duration cannot be null");
        validateDuration(minutes);
        this.minute = minutes;
    }

    /**
     * Protected no-args constructor for JPA.
     */
    protected ShowDuration() {}

    /**
     * Validates the duration value.
     *
     * @param minutes the number of minutes to validate
     * @throws IllegalArgumentException if the value is less than or equal to 0 or greater than 59
     */
    public void validateDuration(int minutes) {
        if (minutes <= 0 || minutes > 59) {
            throw new IllegalArgumentException("The duration must be between 0 and 59 minutes");
        }
    }

    /**
     * Factory method to create a new {@code ShowDuration} instance.
     *
     * @param minutes the number of minutes for the show duration
     * @return a new {@code ShowDuration} object
     */
    public static ShowDuration valueOf(final int minutes) {return new ShowDuration(minutes);}

    /**
     * Returns a string representation of the show duration.
     *
     * @return a string in the format "Xminutes"
     */
    @Override
    public String toString() {return minute + "minutes";}

    /**
     * Checks whether another object is equal to this {@code ShowDuration}.
     *
     * @param o the other object
     * @return {@code true} if the other object is a {@code ShowDuration} with the same minute value
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ShowDuration that = (ShowDuration) o;
        return minute == that.minute;
    }

    /**
     * Returns the hash code for this {@code ShowDuration}.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(minute);
    }
}
