package shodrone.customerManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 * Represents the full name of a customer.
 * <p>
 * This value object is immutable and validated to ensure it is non-null and non-empty.
 */
@Embeddable
public class CustomerName implements ValueObject {
    private static final long serialVersionUID = 1L;

    @Column(nullable = false)
    private String name;

    /**
     * Constructs a {@code CustomerName} with a validated name.
     *
     * @param name the name of the customer
     * @throws IllegalArgumentException if the name is null or empty
     */
    protected CustomerName(String name) {
        Preconditions.nonEmpty(name, " Name should neither be null nor empty");
        this.name = name;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected CustomerName() {
        // for ORM only
    }

    /**
     * Static factory method to create a {@code CustomerName} instance.
     *
     * @param name the name of the customer
     * @return a new {@code CustomerName} instance
     */
    public static CustomerName valueOf(String name) {
        return new CustomerName(name);
    }

    /**
     * Returns the customer's name as a string.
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
        if (!(o instanceof CustomerName)) return false;
        CustomerName that = (CustomerName) o;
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
