package shodrone.common.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 * A value object representing a user's address.
 * <p>
 * This class is immutable and designed to be embedded within other JPA entities.
 * It enforces non-null, non-empty input upon creation and supports comparison, equality, and serialization.
 */
@Embeddable
public class Address implements ValueObject, Comparable<Address> {
    private static final long serialVersionUID = 1L;

    @Column(nullable = false)
    private String address;

    /**
     * Constructs an Address with the provided string.
     *
     * @param address the textual representation of the address.
     * @throws IllegalArgumentException if the address is null or empty.
     */
    protected Address(final String address) {
        Preconditions.nonEmpty(address, "Address should neither be null nor empty");
        this.address = address;
    }

    /**
     * Protected no-args constructor required by JPA.
     */
    protected Address() {
        // for ORM only
    }

    /**
     * Factory method for creating an Address instance.
     *
     * @param address the address string.
     * @return a new {@code Address} instance.
     */
    public static Address valueOf(final String address) {
        return new Address(address);
    }

    /**
     * Returns the string representation of this address.
     *
     * @return the address string.
     */
    @Override
    public String toString() {
        return this.address;
    }

    /**
     * Compares this address to another address lexicographically.
     *
     * @param o the other address to compare to.
     * @return a negative integer, zero, or a positive integer as this address
     *         is less than, equal to, or greater than the specified address.
     */
    @Override
    public int compareTo(final Address o) {
        return this.address.compareTo(o.address);
    }

    /**
     * Determines if another object is equal to this address.
     *
     * @param o the object to compare with.
     * @return {@code true} if the objects are the same or contain the same address value.
     */
    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (!(o instanceof Address)) return false;
        final Address that = (Address) o;
        return this.address.equals(that.address);
    }

    /**
     * Computes the hash code of this address.
     *
     * @return the hash code.
     */
    @Override
    public int hashCode() {
        return this.address.hashCode();
    }
}
