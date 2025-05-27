package shodrone.templateManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;

import java.util.regex.Pattern;

/**
 * A value object representing the format of a template file.
 * <p>
 * The {@code TemplateFormat} enforces constraints that ensure the filename is not null or empty
 * and matches a valid text file pattern (i.e., ends with {@code .txt}).
 * </p>
 */
public class TemplateFormat implements ValueObject {
    private static final long serialVersionUID = 1L;

    /**
     * Regular expression to validate a filename ending with ".txt"
     */
    private static final Pattern VALID_FILE_FORMAT = Pattern.compile("^[\\w,\\s-]+\\.txt$");

    @Column(nullable = false)
    private String fileName;

    /**
     * Constructs a {@code TemplateFormat} with a validated file name.
     *
     * @param fileName the name of the file
     * @throws IllegalArgumentException if the file name is null, empty, or not a valid text file name
     */
    protected TemplateFormat(String fileName) {
        Preconditions.nonEmpty(fileName, "Template format should neither be null nor empty");
        Preconditions.matches(VALID_FILE_FORMAT, fileName, "Template format should be a valid text file");
        this.fileName = fileName;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected TemplateFormat() {
        // for ORM only
    }

    /**
     * Factory method to create a {@code TemplateFormat} instance.
     *
     * @param fileName the name of the template file
     * @return a validated {@code TemplateFormat} instance
     * @throws IllegalArgumentException if the file name does not meet domain constraints
     */
    public static TemplateFormat valueOf(String fileName) {
        return new TemplateFormat(fileName);
    }

    /**
     * Returns the string representation of the template format (i.e., the file name).
     *
     * @return the template file name
     */
    @Override
    public String toString() {
        return this.fileName;
    }

    /**
     * Determines equality based on the file name.
     *
     * @param o the object to compare
     * @return {@code true} if both instances represent the same file name
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TemplateFormat)) return false;
        TemplateFormat that = (TemplateFormat) o;
        return this.fileName.equals(that.fileName);
    }

    /**
     * Returns a hash code based on the file name.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return this.fileName.hashCode();
    }
}
