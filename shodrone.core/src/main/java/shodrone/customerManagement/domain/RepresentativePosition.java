package shodrone.customerManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.regex.Pattern;

/**
 * Represents the position or title of a legal representative.
 * <p>
 * This value object is immutable and validated using a regular expression
 * to allow common punctuation and international characters.
 */
@Embeddable
public class RepresentativePosition implements ValueObject {
    private static final long serialVersionUID = 1L;

    /**
     * Valid position name: allows letters, marks, numbers, and common punctuation.
     */
    private static final Pattern VALID_POSITION_REGEX = Pattern.compile("^[\\pL\\pM\\p{Nl}][\\pL\\pM\\p{Nl} ',.\\-]*$", Pattern.UNICODE_CASE);

    @Column(nullable = false)
    private String position;

    /**
     * Creates a new {@code RepresentativePosition}, validating its format.
     *
     * @param position the representative's position
     * @throws IllegalArgumentException if the input is null, empty, or invalid
     */
    protected RepresentativePosition(final String position) {
        Preconditions.nonEmpty(position, "Position should neither be null nor empty");
        Preconditions.matches(VALID_POSITION_REGEX, position, "Invalid Position: " + position);
        this.position = position;
    }

    /**
     * Protected no-args constructor for JPA only.
     */
    protected RepresentativePosition() {
        // for ORM only
    }

    /**
     * Static factory method to create a {@code RepresentativePosition}.
     *
     * @param position the representative's position
     * @return a validated {@code RepresentativePosition} instance
     */
    public static RepresentativePosition valueOf(final String position) {
        return new RepresentativePosition(position);
    }

    /**
     * Returns the position as a string.
     *
     * @return the position
     */
    @Override
    public String toString() {
        return this.position;
    }

    /**
     * Equality based on the position string.
     *
     * @param o the object to compare
     * @return {@code true} if both objects have the same position value
     */
    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (!(o instanceof RepresentativePosition)) return false;
        RepresentativePosition other = (RepresentativePosition) o;
        return this.position.equals(other.position);
    }

    /**
     * Hash code based on the position string.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return this.position.hashCode();
    }
}
