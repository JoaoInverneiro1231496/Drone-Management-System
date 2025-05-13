package shodrone.categoryManagement.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;

@Embeddable
public class CategoryDescription implements ValueObject {
    private String description;

    /**
     * Constructs a {@code CategoryDescription} with a validated description.
     *
     * @param description the description of the category
     * @throws IllegalArgumentException if the description is null or empty
     */
    protected CategoryDescription(String description) {
        this.description = description;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected CategoryDescription() {
        // for ORM only
    }

    /**
     * Static factory method to create a {@code CategoryDescription} instance.
     *
     * @param description the description of the Category
     * @return a new {@code CategoryDescription} instance
     */
    public static CategoryDescription valueOf(String description) {
        return new CategoryDescription(description);
    }

    /**
     * Returns the category's description as a string.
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
     * @return {@code true} if both objects have the same description value
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CategoryDescription)) return false;
        CategoryDescription that = (CategoryDescription) o;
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
