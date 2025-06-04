package shodrone.figureManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;

import java.util.regex.Pattern;

public class FigureDSL implements ValueObject {

    private static final long serialVersionUID = 1L;

    private static final Pattern VALID_FILE_NAME_PATTERN = Pattern.compile("^[\\w,\\s-]+\\.txt");

    @Column(nullable = false)
    private String fileName;

    /**
     * Constructs a new {@code FigureDSL} with the specified file name.
     *
     * @param fileName the name of the file describing the figure (DSL)
     * @throws NullPointerException if {@code fileName} is null
     * @throws IllegalArgumentException if {@code fileName} does not match the expected pattern
     */
    protected FigureDSL(String fileName) {
        Preconditions.nonNull(fileName, "File name cannot be null");
        Preconditions.matches(VALID_FILE_NAME_PATTERN, fileName, "File name must be in a valid format (.txt file)");

        this.fileName = fileName;
    }

    /**
     * Protected no-args constructor for JPA.
     */
    protected FigureDSL() {}

    /**
     * Static factory method to create a new {@code FigureDSL} instance.
     *
     * @param fileName the name of the DSL file
     * @return a new instance of {@code FigureDSL}
     */
    public static FigureDSL valueOf(String fileName) {return new FigureDSL(fileName);}


    /**
     * Returns the DSL's fileName as a string.
     *
     * @return the fileName
     */
    @Override
    public String toString() {
        return fileName;
    }

    /**
     * Determines equality based on the fileName string.
     *
     * @param o the object to compare
     * @return {@code true} if both objects have the same fileName value
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FigureDSL)) return false;
        FigureDSL that = (FigureDSL) o;
        return this.fileName.equals(that.fileName);
    }

    /**
     * Returns a hash code based on the fileName string.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return this.fileName.hashCode();
    }
}
