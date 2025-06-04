package shodrone.common.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;

import java.util.regex.Pattern;

/**
 * A value object representing the plugin's file name
 * <p>
 * The {@code PluginFileName} enforces constraints that ensure the filename is not null or empty
 * and matches a valid ANTLR file (i.e., ends with {@code .g4}).
 * </p>
 */
public class PluginFileName implements ValueObject {
    private static final long serialVersionUID = 1L;

    /**
     * Regular expression to validate a filename ending with ".g4"
     */
    private static final Pattern VALID_PLUGIN_FORMAT = Pattern.compile("^[\\w,\\s-]+\\.g4$");

    @Column(nullable = false)
    private String fileName;

    /**
     * Constructs a {@code PluginFileName} with a validated file name.
     *
     * @param fileName the name of the file
     * @throws IllegalArgumentException if the file name is null, empty, or not a valid ANTLR file
     */
    protected PluginFileName(String fileName) {
        Preconditions.nonNull(fileName, "Plugin file should neither be null nor empty");
        Preconditions.matches(VALID_PLUGIN_FORMAT, fileName, "Plugin file should be a valid ANTLR file");
        this.fileName = fileName;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected PluginFileName() {
        // for ORM only
    }

    /**
     * Factory method to create a {@code PluginFileName} instance.
     *
     * @param fileName the name of the plugin file
     * @return a validated {@code PluginFileName} instance
     * @throws IllegalArgumentException if the file name does not meet domain constraints
     */
    public static PluginFileName valueOf(String fileName) {
        return new PluginFileName(fileName);
    }

    /**
     * Returns the string representation of the plugin file
     *
     * @return the plugin file name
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
        if (!(o instanceof PluginFileName)) return false;
        PluginFileName that = (PluginFileName) o;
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
