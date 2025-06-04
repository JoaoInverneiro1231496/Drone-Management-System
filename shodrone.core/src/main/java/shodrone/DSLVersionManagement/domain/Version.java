package shodrone.DSLVersionManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;

import java.util.regex.Pattern;

/**
 * A value object representing the version of a DSL, following semantic versioning format (e.g., {@code 1.0.0}).
 * <p>
 * The version string must follow the format {@code #.#.#}, where each component is a non-negative integer.
 * </p>
 */
public class Version implements ValueObject {
    private static final long serialVersionUID = 1L;

    /**
     * Regular expression to validate semantic versioning pattern (#.#.#)
     */
    private static final Pattern VALID_VERSION_REGEX = Pattern.compile("^[0-9]+\\.[0-9]+\\.[0-9]+$");

    @Column(nullable = false, unique = true)
    private String version;

    /**
     * Constructs a {@code Version} instance from the given string,
     * validating its format.
     *
     * @param version the version string in the format {@code #.#.#}
     * @throws IllegalArgumentException if the string is null, empty, or does not match the required format
     */
    protected Version(final String version) {
        Preconditions.nonEmpty(version, "Version cannot be null nor empty");
        Preconditions.matches(VALID_VERSION_REGEX, version, "Version format is incorrect; use the pattern #.#.#");
        this.version = version;
    }

    /**
     * Protected no-args constructor required by JPA.
     */
    protected Version() {
        // for ORM only
    }

    /**
     * Static factory method to create a {@code Version} instance.
     *
     * @param version the version string
     * @return a validated {@code Version} instance
     * @throws IllegalArgumentException if the string is null, empty, or incorrectly formatted
     */
    public static Version valueOf(final String version) {
        return new Version(version);
    }

    /**
     * Returns the version string.
     *
     * @return the version string
     */
    @Override
    public String toString() {
        return version;
    }

    /**
     * Compares this {@code Version} to another object for equality.
     *
     * @param o the object to compare to
     * @return true if the other object is a {@code Version} with the same version string
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Version)) return false;
        final Version that = (Version) o;
        return this.version.equals(that.version);
    }

    /**
     * Computes the hash code of this {@code Version}.
     *
     * @return the hash code.
     */
    @Override
    public int hashCode() {
        return this.version.hashCode();
    }
}
