package shodrone.showRequestManagement.domain;

import shodrone.common.domain.Address;
import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

/**
 * A value object representing the location where a drone show will be held.
 * <p>
 * Encapsulates the address and the required height (e.g., minimum clearance) of the location.
 * Ensures basic validation and supports persistence via JPA.
 * </p>
 *
 * <p>
 * This class is marked as {@link jakarta.persistence.Embeddable}, allowing it to be used as an
 * embedded component in JPA entities. It implements {@link eapli.framework.domain.model.ValueObject}.
 */
@Embeddable
public class ShowPlace implements ValueObject {
    private static final long serialVersionUID = 1L;

    @Column (name = "address")
    private Address address;
    @Column (name = "height")
    private int height;

    /**
     * Constructs a new {@code ShowPlace} with the given address and height.
     *
     * @param address the address of the show location (must not be null)
     * @param height the height requirement for the show (must not be null)
     * @throws NullPointerException if any argument is null
     */
    protected ShowPlace(Address address, int height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be greater than 0");
        }
        Preconditions.nonNull(address, "Address cannot be null");

        this.address = address;
        this.height = height;
    }

    /**
     * Protected no-args constructor for JPA.
     */
    protected ShowPlace() {}

    /**
     * Static factory method to create a new {@code ShowPlace} instance.
     *
     * @param address the address of the show location
     * @param height the required height of the location
     * @return a new {@code ShowPlace} instance
     */
    public static ShowPlace valueOf(Address address, int height) {return  new ShowPlace(address, height);}

    /**
     * Gets the address of the show place.
     *
     * @return the address
     */
    public Address getAddress() {return address;}

    /**
     * Gets the height requirement of the show place.
     *
     * @return the height
     */
    public int getHeight() {return height;}

    /**
     * Returns a string representation of this object.
     *
     * @return a string in the format "ShowPlace(address, height)"
     */
    @Override
    public String toString() {return "ShowPlace(" + address + ", " + height + ")";}

    /**
     * Checks equality between this {@code ShowPlace} and another object.
     *
     * @param o the object to compare
     * @return {@code true} if the other object is a {@code ShowPlace} with the same address and height
     */
    @Override
    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof ShowPlace)) return false;
        final ShowPlace other = (ShowPlace) o;
        return this.address.equals(other.address) && this.height == other.height;
    }

    /**
     * Computes the hash code for this {@code ShowPlace}.
     *
     * @return the hash code based on address and height
     */
    @Override
    public int hashCode() {
        return Objects.hash(address, height);
    }
}
