package shodrone.categoryManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;

/**
 * Represents the name of a category.
 * <p>
 * This value object is immutable and validated to ensure it is non-null and non-empty.
 */
@Embeddable
public class CategoryName implements ValueObject {

    private String name;

    /**
     * Constructs a {@code CategoryName} with a validated name.
     *
     * @param name the name of the category
     * @throws IllegalArgumentException if the name is null or empty
     */
    protected CategoryName(String name) {
        Preconditions.nonEmpty(name, "Name should neither be null nor empty");
        this.name = name;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected CategoryName() {
        // for ORM only
    }

    /**
     * Static factory method to create a {@code CategoryName} instance.
     *
     * @param name the name of the Category
     * @return a new {@code CategoryName} instance
     */
    public static CategoryName valueOf(String name) {
        return new CategoryName(name);
    }

    /**
     * Returns the category's name as a string.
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
        if (!(o instanceof CategoryName)) return false;
        CategoryName that = (CategoryName) o;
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
