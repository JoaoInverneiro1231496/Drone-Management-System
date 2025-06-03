package shodrone.droneManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Objects;
import java.util.Optional;

/**
 * A value object representing a drone status date range.
 * <p>
 * This includes a required start date and an optional end date.
 * The dates are represented using {@link Calendar} and formatted as {@code dd/MM/yyyy}.
 * </p>
 *
 * <p>
 * This class ensures:
 * <ul>
 *     <li>The start date is always provided and non-null.</li>
 *     <li>The end date (if provided) must not precede the start date.</li>
 *     <li>Dates are handled in a consistent format for parsing and display.</li>
 * </ul>
 * </p>
 */
@Embeddable
public class DroneStatusDate implements ValueObject {

    private static final long serialVersionUID = 1L;

    @Column
    private Calendar startDate;
    @Column
    private Calendar endDate;

    /**
     * Creates a new {@code DroneStatusDate} instance with both start and optional end date.
     *
     * @param startDate the start date (non-null)
     * @param endDate the end date (nullable)
     * @throws NullPointerException if the start date is null
     */
    public DroneStatusDate(Calendar startDate, Calendar endDate) {
        Preconditions.nonNull(startDate);

        this.startDate = startDate;
        this.endDate = endDate;
    }

    /**
     * Protected no-argument constructor for JPA.
     */
    protected DroneStatusDate() {}

    /**
     * Creates a {@code DroneStatusDate} with only a start date.
     *
     * @param startDate the start date as a string in "dd/MM/yyyy" format
     * @return a {@code DroneStatusDate} instance with no end date
     * @throws ParseException if the date string is not in the expected format
     * @throws IllegalArgumentException if the string is empty
     */
    public static DroneStatusDate withStartDateOnly(String startDate) throws ParseException {
        Preconditions.nonEmpty(startDate);

        Calendar date = Calendar.getInstance();
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

        date.setTime(formatter.parse(startDate));

        return new DroneStatusDate(date, null);
    }

    /**
     * Creates a {@code DroneStatusDate} with both start and end dates.
     *
     * @param startDate the start date string in "dd/MM/yyyy" format
     * @param endDate the end date string in "dd/MM/yyyy" format
     * @return a {@code DroneStatusDate} instance with both dates
     * @throws ParseException if either date is not parsable
     * @throws IllegalArgumentException if any date is empty or if end date is before start date
     */
    public static DroneStatusDate withBothDates(String startDate, String endDate) throws ParseException {
        Preconditions.nonEmpty(startDate);
        Preconditions.nonEmpty(endDate);

        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

        Calendar start = Calendar.getInstance();
        Calendar end = Calendar.getInstance();

        start.setTime(formatter.parse(startDate));
        end.setTime(formatter.parse(endDate));

        if(end.before(startDate)) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }

        return new DroneStatusDate(start, end);
    }

    /**
     * Returns the start date of this status.
     *
     * @return the start {@link Calendar} date
     */
    public Calendar getStartDate() {return startDate;}

    /**
     * Returns the optional end date of this status.
     *
     * @return an {@link Optional} containing the end date if present
     */
    public Optional<Calendar> getEndDate() {return Optional.ofNullable(endDate);}

    /**
     * Formats both start and end dates as a human-readable string.
     * If the end date is not set, it returns "ongoing".
     *
     * @return a string representation like "01/01/2024 - 10/01/2024" or "01/01/2024 - ongoing"
     */
    public String formattedDates(){
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        String startDateString = sdf.format(startDate.getTime());
        String endDateString = (endDate != null) ? endDate.toString() : "ongoing";

        return startDateString + " - " + endDateString;
    }

    /**
     * Compares this instance with another {@code DroneStatusDate} for equality.
     *
     * @param o the object to compare to
     * @return {@code true} if both start and end dates are equal
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DroneStatusDate that = (DroneStatusDate) o;
        return Objects.equals(startDate, that.startDate) && Objects.equals(endDate, that.endDate);
    }

    /**
     * Returns a hash code based on both start and end dates.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(startDate, endDate);
    }
}
