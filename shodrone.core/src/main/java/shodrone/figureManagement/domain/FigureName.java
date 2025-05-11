package shodrone.figureManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;

@Embeddable
public class FigureName implements ValueObject {

    private String name;

    /**
     * Constructs a {@code FigureName} with a validated name.
     *
     * @param name the name of the figure
     * @throws IllegalArgumentException if the name is null or empty
     */
    protected FigureName(String name) {
        Preconditions.nonEmpty(name, "Name should neither be null nor empty");
        this.name = name;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected FigureName() {
        // for ORM only
    }

    /**
     * Static factory method to create a {@code FigureName} instance.
     *
     * @param name the name of the Figure
     * @return a new {@code FigureName} instance
     */
    public static FigureName valueOf(String name) {
        return new FigureName(name);
    }

    /**
     * Returns the figure's name as a string.
     *
     * @return the name
     */
    @Override
    public String toString() {
        return name;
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
        if (!(o instanceof FigureName)) return false;
        FigureName that = (FigureName) o;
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
