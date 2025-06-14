package shodrone.showProposalManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;
import java.util.regex.Pattern;

@Embeddable
public class Coordinates implements ValueObject {
    private static final long serialVersionUID = 1L;

    /** The gps coordinates of the place */
    @Column(name = "coordinates")
    private String coordinates;

    private static final Pattern GPS_COORDINATES_PATTERN = Pattern.compile(
            "(\\d+)°(\\d+)'(\\d+(?:\\.\\d+)?)\"([NSEW])\\s+(\\d+)°(\\d+)'(\\d+(?:\\.\\d+)?)\"([NSEW])"
    );

    /**
     * Constructs a new {@code Coordinates} with the gps coordinates
     *
     * @param gps the gps coordinates string (cannot be null and has to be valid)
     * @throws NullPointerException if the position is null
     */
    protected Coordinates(String gps) {

        Preconditions.nonNull(gps, "Coordinates cannot be null");
        Preconditions.matches(GPS_COORDINATES_PATTERN, gps, "Coordinates should be: 11°1'11.1\"N 1°11'11.1\"W");

        this.coordinates = coordinates;
    }

    /**
     * Protected no-args constructor for JPA.
     */
    protected Coordinates() {}

    /**
     * Creates a new {@code Coordinates} instance.
     *
     * @param gps the gps coordinates string
     * @return a new {@code Coordinates} instance
     */
    public static Coordinates valueOf(String gps) {
        return new Coordinates(gps);
    }

    /**
     * Gets the coordinates value.
     *
     * @return the coordinates value as a String
     */
    public String coordinates() {
        return this.coordinates;
    }

    /**
     * Returns a string representation of the gps coordinates.
     *
     * @return the coordinates value as a string
     */
    @Override
    public String toString() {
        return this.coordinates;
    }

    /**
     * Determines whether this object is the same as another domain entity.
     *
     * @param o another object
     * @return {@code true} if both represent the same entity
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Coordinates)) return false;
        Coordinates that = (Coordinates) o;
        return this.coordinates.equals(that.coordinates);
    }

    /**
     * Returns the hash code for this coordinates.
     *
     * @return the hash code based on the position value
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(coordinates);
    }
}
