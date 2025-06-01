package shodrone.droneModelManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.regex.Pattern;

/**
 * Represents the name of a drone model as a value object.
 * <p>
 * The {@code ModelName} class enforces validation rules to ensure that
 * the model name adheres to a specific format
 *
 * <p>
 * This class is an embeddable JPA value object and is immutable after construction.
 * </p>
 */
@Embeddable
public class ModelName implements ValueObject {
    private static final long serialVersionUID = 1L;

    private static final Pattern MODEL_NAME_REGEX = Pattern.compile("^[A-Za-z][A-Za-z0-9 _-]{2,29}$");

    @Column(nullable = false)
    private String name;

    /**
     * Constructs a new {@code ModelName} after validating the format.
     *
     * @param name the model name string
     * @throws IllegalArgumentException if the name is empty or does not match the required format
     */
    protected ModelName(String name) {
        Preconditions.nonEmpty(name, "The Model name should not be empty");
        Preconditions.matches(MODEL_NAME_REGEX, name, "Model Name with an invalid format");
        this.name = name;
    }

    /**
     * Protected no-args constructor for JPA.
     */
    protected ModelName() {}

    /**
     * Factory method to create a {@code ModelName} instance.
     *
     * @param name the name string to wrap
     * @return a validated {@code ModelName} object
     */
    public static ModelName valueOf(String name) {return new ModelName(name);}

    /**
     * Returns the string representation of the model name.
     *
     * @return the model name string
     */
    @Override
    public String toString() {return name;}

    /**
     * Compares this model name to another object for equality.
     *
     * @param obj the object to compare with
     * @return {@code true} if the other object is a {@code ModelName} with the same name, {@code false} otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(!(obj instanceof ModelName)) return false;
        ModelName that = (ModelName)obj;
        return this.name.equals(that.name);
    }

    /**
     * Computes the hash code for this model name.
     *
     * @return the hash code of the internal name string
     */
    public int hashCode() {return this.name.hashCode();}
}
