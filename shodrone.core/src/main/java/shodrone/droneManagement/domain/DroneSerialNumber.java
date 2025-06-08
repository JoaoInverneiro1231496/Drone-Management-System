package shodrone.droneManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;

import java.util.regex.Pattern;

/**
 * Value object representing a drone's serial number.
 * <p>
 * This class ensures that all serial numbers follow a specific format and are
 * valid non-empty strings composed of uppercase letters and digits.
 * </p>
 */
@Embeddable
public class DroneSerialNumber implements ValueObject, Comparable<DroneSerialNumber> {

    private static final long serialVersionUID = 1L;

    /** Regular expression used to validate the serial number format. */
    private static final Pattern SERIAL_NUMBER_REGEX = Pattern.compile("^[A-Z]{2,3}-\\d{4,8}$\n");

    @Column
    private String serialNumber;

    /**
     * Creates a new {@code DroneSerialNumber} instance with the specified value.
     *
     * @param serialNumber the serial number string
     * @throws IllegalArgumentException if the serial number is empty or does not match the expected format
     */
    public DroneSerialNumber(String serialNumber) {
        Preconditions.nonEmpty(serialNumber);
        Preconditions.matches(SERIAL_NUMBER_REGEX, serialNumber, "Serial number is invalid");

        this.serialNumber = serialNumber;
    }

    /**
     * Protected no-args constructor for JPA.
     */
    protected DroneSerialNumber() {}

    /**
     * Static factory method for creating a {@code DroneSerialNumber} instance.
     *
     * @param serialNumber the serial number string
     * @return a new {@code DroneSerialNumber} instance
     */
    public static DroneSerialNumber valueOf(String serialNumber) {return new DroneSerialNumber(serialNumber);}

    /**
     * Returns the string representation of this serial number.
     *
     * @return the serial number as a string
     */
    @Override
    public String toString() {return serialNumber;}

    /**
     * Checks equality based on the serial number string.
     *
     * @param o the object to compare to
     * @return {@code true} if the serial numbers are equal, {@code false} otherwise
     */
    @Override
    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof DroneSerialNumber)) return false;
        DroneSerialNumber other = (DroneSerialNumber) o;
        return serialNumber.equals(other.serialNumber);
    }

    /**
     * Computes the hash code based on the serial number string.
     *
     * @return hash code of the serial number
     */
    @Override
    public int hashCode() {return serialNumber.hashCode();}

    /**
     * Compares this serial number with another for ordering.
     *
     * @param o the other {@code DroneSerialNumber} to compare to
     * @return a negative integer, zero, or a positive integer as this serial number
     *         is less than, equal to, or greater than the specified one
     */
    @Override
    public int compareTo(DroneSerialNumber o) {
        return this.serialNumber.compareTo(o.serialNumber);
    }
}
