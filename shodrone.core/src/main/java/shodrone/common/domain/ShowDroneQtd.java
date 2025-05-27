package shodrone.common.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

/**
 * A value object that represents the quantity of drones required for a show.
 * <p>
 * Ensures the encapsulation of a single integer value, with basic validation and
 * support for persistence via JPA.
 * </p>
 *
 * <p>
 * This class is marked as {@link jakarta.persistence.Embeddable}, allowing it to be embedded in
 * other JPA entities. It implements the {@link eapli.framework.domain.model.ValueObject} interface
 * from the EAPLI framework.
 */
@Embeddable
public class ShowDroneQtd implements ValueObject {
    private static final long serialVersionUID = 1L;

    @Column
    private int quantity;

    /**
     * Constructs a new {@code ShowDroneQtd} with the specified quantity.
     *
     * @param quantity the number of drones required (must not be null)
     * @throws IllegalArgumentException if the quantity is lesser than 0
     */
    protected ShowDroneQtd(int quantity) {
        Preconditions.isPositive(quantity, "The quantity of drones must be greater than 0");

        this.quantity = quantity;
    }

    /**
     * Protected no-args constructor for JPA.
     */
    protected ShowDroneQtd() {}

    /**
     * Static factory method to create a new {@code ShowDroneQtd} instance.
     *
     * @param quantity the number of drones
     * @return a new {@code ShowDroneQtd} instance
     */
    public static ShowDroneQtd valueOf(int quantity) {return  new ShowDroneQtd(quantity);}

    /**
     * Retrieves the value of this drone quantity.
     *
     * @return the integer value of the quantity of drones
     */
    public int value() {return this.quantity;}

    /**
     * Returns a string representation of this object.
     *
     * @return the string in the format "DroneQtd: X"
     */
    @Override
    public String toString() {
        return quantity + " units";
    }

    /**
     * Compares this object to another for equality.
     *
     * @param o the other object
     * @return {@code true} if both objects have the same quantity value
     */
    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final ShowDroneQtd that = (ShowDroneQtd) o;
        return quantity == that.quantity;
    }

    /**
     * Computes the hash code for this object.
     *
     * @return the hash code based on the quantity
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(quantity);
    }
}
