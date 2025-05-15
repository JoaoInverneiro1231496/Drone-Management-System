package shodrone.showRequestManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;


import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Objects;
import java.util.regex.Pattern;


/**
 * A value object representing the date and time of a show.
 * <p>
 * Combines {@link LocalDate} and {@link LocalTime} to represent a full datetime.
 * Ensures that the date/time is in the correct format and is not in the past.
 * </p>
 *
 * <p>
 * This class is a JPA embeddable component and part of the domain layer.
 * It is immutable and implements {@link ValueObject} from the EAPLI framework.
 */
@Embeddable
public class ShowDate implements ValueObject {
    private static final long serialVersionUID = 1L;

    @Column
    private LocalDate date;
    @Column
    private LocalTime time;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    private static final Pattern DATE_PATTERN = Pattern.compile("^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/([0-9]{4})$");
    private static final Pattern TIME_PATTERN = Pattern.compile("^([01][0-9]|2[0-3]):[0-5][0-9]$");

    /**
     * Constructs a {@code ShowDate} from a {@link LocalDate} and {@link LocalTime}.
     *
     * @param date the show date (must not be null and must match format dd/MM/yyyy)
     * @param time the show time (must not be null and must match format HH:mm)
     * @throws NullPointerException if {@code date} or {@code time} is null
     * @throws IllegalArgumentException if the datetime is in the past
     */
    protected ShowDate(LocalDate date, LocalTime time) {

        //Checks if it's not null
        Preconditions.nonNull(date);
        Preconditions.nonNull(time);

        //Checks the format
        Preconditions.matches(DATE_PATTERN, date.format(DATE_FORMATTER), "Invalid date format, should be DD/MM/YYYY");
        Preconditions.matches(TIME_PATTERN, String.valueOf(time), "Invalid time format, should be HH:mm");


        this.date = date;
        this.time = time;

        //Validates if it's not in the past
        validateDateTime();
    }

    /**
     * Protected no-args constructor for JPA.
     */
    protected ShowDate() {}

    /**
     * Validates that the combined date and time is not in the past.
     *
     * @throws IllegalArgumentException if the datetime is before the current moment
     */
    private void validateDateTime(){
        LocalDateTime dateTime = LocalDateTime.of(date, time);

        if (dateTime.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Show date cannot be in the past");
        }
    }

    /**
     * Factory method to create a {@code ShowDate} from date and time strings.
     *
     * @param dateStr the date string in format dd/MM/yyyy
     * @param timeStr the time string in format HH:mm
     * @return a new {@code ShowDate} instance
     * @throws DateTimeParseException if the input strings are not in the correct format
     */
    public static ShowDate valueOf(final String dateStr, final String timeStr) {

        return new ShowDate(LocalDate.parse(dateStr, DATE_FORMATTER), LocalTime.parse(timeStr));}

    /**
     * Gets the date part of the show.
     *
     * @return the {@link LocalDate}
     */
    public LocalDate getDate() {return date;}

    /**
     * Gets the time part of the show.
     *
     * @return the {@link LocalTime}
     */
    public LocalTime getTime() {return time;}

    /**
     * Returns the string representation of the show datetime in the format: dd/MM/yyyy HH:mm.
     *
     * @return the formatted datetime string
     */
    @Override
    public String toString() {
        return date.format(DATE_FORMATTER) + " " + time.format(TIME_FORMATTER);
    }

    public String dateToString() {
        return date.format(DATE_FORMATTER);
    }

    public String timeToString() {
        return time.format(TIME_FORMATTER);
    }

    /**
     * Checks equality based on date and time values.
     *
     * @param o the other object
     * @return {@code true} if both objects represent the same datetime
     */
    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        ShowDate showDate = (ShowDate) o;
        return date.equals(showDate.date) && time.equals(showDate.time);
    }

    /**
     * Computes the hash code based on date and time.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(date, time);
    }
}
