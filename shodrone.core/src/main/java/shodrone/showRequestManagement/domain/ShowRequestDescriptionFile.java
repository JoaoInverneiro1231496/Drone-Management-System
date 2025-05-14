package shodrone.showRequestManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * A value object that encapsulates the filename of a file describing a drone show request.
 * <p>
 * Ensures that the filename is not null and follows a valid format, allowing only `.pdf`, `.txt`, or `.docx` extensions.
 * </p>
 *
 * <p>This class is {@link jakarta.persistence.Embeddable} and can be embedded within JPA entities.
 * It implements the {@link eapli.framework.domain.model.ValueObject} interface.
 * </p>
 */
@Embeddable
public class ShowRequestDescriptionFile implements ValueObject {
    private static final long serialVersionUID = 1L;

    private static final Pattern VALID_FILE_NAME_PATTERN = Pattern.compile("^[\\w,\\s-]+\\.(pdf|txt|docx)$");

    @Column(nullable = false)
    private String fileName;

    /**
     * Constructs a new {@code ShowRequestDescriptionFile} with the specified file name.
     *
     * @param fileName the name of the file describing the show request
     * @throws NullPointerException if {@code fileName} is null
     * @throws IllegalArgumentException if {@code fileName} does not match the expected pattern
     */
    protected ShowRequestDescriptionFile(String fileName) {
        Preconditions.nonNull(fileName, "File name cannot be null");
        Preconditions.matches(VALID_FILE_NAME_PATTERN, fileName, "File name must be in a valid format");

        this.fileName = fileName;
    }

    /**
     * Protected no-args constructor for JPA.
     */
    protected ShowRequestDescriptionFile() {}

    /**
     * Static factory method to create a new {@code ShowRequestDescriptionFile} instance.
     *
     * @param fileName the name of the description file
     * @return a new instance of {@code ShowRequestDescriptionFile}
     */
    public static ShowRequestDescriptionFile valueOf(String fileName) {return new ShowRequestDescriptionFile(fileName);}

    /**
     * Returns the file name of this show request description.
     *
     * @return the file name
     */
    public String getFileName() {return fileName;}

    /**
     * Returns a string representation of this object.
     *
     * @return a formatted string containing the file name
     */
    @Override
    public String toString(){
        return String.format("ShowRequestDescriptionFile [fileName=%s]", fileName);
    }

    /**
     * Checks whether this object is equal to another.
     *
     * @param o the object to compare
     * @return {@code true} if the objects are equal by value
     */
    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final ShowRequestDescriptionFile that = (ShowRequestDescriptionFile) o;
        return Objects.equals(fileName, that.fileName);
    }

    /**
     * Returns a hash code for this object.
     *
     * @return a hash code based on the file name
     */
    @Override
    public int hashCode() {
        return Objects.hash(fileName);
    }
}
