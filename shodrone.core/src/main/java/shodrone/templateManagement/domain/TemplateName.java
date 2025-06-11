package shodrone.templateManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.regex.Pattern;

/**
 * Represents the name of a show proposal template.
 * <p>
 * This value object is immutable and validated to ensure it is non-null and non-empty.
 */
@Embeddable
public class TemplateName implements ValueObject {
    private static final long serialVersionUID = 1L;

    /**
     * Regular expression pattern for validating allowed characters:
     * only alphanumeric characters and spaces.
     */
    private static final Pattern VALID_NAME = Pattern.compile("^[\\p{L}0-9 ]+$");

    @Column(nullable = false)
    private String name;

    /**
     * Constructs a {@code TemplateName} with a validated name.
     *
     * @param name the name of the template
     * @throws IllegalArgumentException if the name is null, empty, or contains invalid characters
     */
    protected TemplateName(String name) {
        Preconditions.nonEmpty(name, "Template name should neither be null nor empty");
        Preconditions.matches(VALID_NAME, name, "Template name cannot contain special characters");
        this.name = name;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected TemplateName() {
        // for ORM only
    }

    /**
     * Static factory method for creating a {@code TemplateName}.
     *
     * @param name the template name
     * @return a validated {@code TemplateName} instance
     * @throws IllegalArgumentException if the name does not meet domain constraints
     */
    public static TemplateName valueOf(String name) {
        return new TemplateName(name);
    }

    /**
     * Returns the string representation of the template name.
     *
     * @return the template name
     */
    @Override
    public String toString() {
        return this.name;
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
        if (!(o instanceof TemplateName)) return false;
        TemplateName that = (TemplateName) o;
        return this.name.equals(that.name);
    }

    /**
     * Returns a hash code based on the name string.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
}
