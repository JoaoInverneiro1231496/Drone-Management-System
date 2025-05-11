package shodrone.figureManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;

@Embeddable
public class FigureDescription implements ValueObject {

    private String description;

    /**
     * Constructs a {@code FigureDescription} with a validated description.
     *
     * @param description the description of the figure
     * @throws IllegalArgumentException if the name is null or empty
     */
    protected FigureDescription(String description) {
        Preconditions.nonEmpty(description, "Name should neither be null nor empty");
        this.description = description;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected FigureDescription() {
        // for ORM only
    }

    /**
     * Static factory method to create a {@code FigureDescription} instance.
     *
     * @param description the description of the Figure
     * @return a new {@code FigureDescription} instance
     */
    public static FigureDescription valueOf(String description) {
        return new FigureDescription(description);
    }

    /**
     * Returns the figure's description as a string.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return description;
    }

    /**
     * Determines equality based on the description string.
     *
     * @param o the object to compare
     * @return {@code true} if both objects have the same name value
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FigureDescription)) return false;
        FigureDescription that = (FigureDescription) o;
        return this.description.equals(that.description);
    }

    /**
     * Returns a hash code based on the description string.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return this.description.hashCode();
    }

}
