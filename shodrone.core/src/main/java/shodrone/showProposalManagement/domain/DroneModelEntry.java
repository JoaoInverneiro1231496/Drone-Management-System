package shodrone.showProposalManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.domain.model.DomainEntity;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.common.domain.ShowDroneQtd;
import shodrone.droneModelManagement.domain.DroneModel;

/**
 * Represents an entry of a specific {@link DroneModel} and the associated {@link ShowDroneQtd} quantity
 * requested or proposed for a drone show or operation.
 *
 * <p>
 * This class is an {@link AggregateRoot} in the show proposal context and is uniquely identified
 * by a system-generated {@link Long} ID. It maps to the database table {@code T_DRONEMODELENTRY}.
 * </p>
 *
 * <p>
 * Each instance enforces:
 * <ul>
 *   <li>Non-null reference to a valid {@code DroneModel}</li>
 *   <li>Non-null and validated {@code ShowDroneQtd} object representing quantity</li>
 * </ul>
 * </p>
 */
@Entity
@Table(
        name = "T_DRONEMODELENTRY"
)
public class DroneModelEntry implements DomainEntity<Long> {
    private static final long serialVersionUID = 1L;

    /**
     * The auto-generated identity for this entry.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The drone model associated with this entry.
     */
    @ManyToOne
    @JoinColumn(name = "model_id")
    private DroneModel model;

    /**
     * The quantity of drones of the given model.
     * Represented using a domain value object for validation and encapsulation.
     */
    @Embedded
    private ShowDroneQtd quantity;

    /**
     * Constructs a new {@code DroneModelEntry} with a specified drone model and quantity.
     *
     * @param model    the drone model to associate with this entry (must not be null)
     * @param quantity the number of drones (must not be null and must pass internal validation)
     * @throws NullPointerException     if model or quantity is null
     * @throws IllegalArgumentException if quantity is invalid as per {@link ShowDroneQtd}
     */
    protected DroneModelEntry(DroneModel model, ShowDroneQtd quantity) {
        Preconditions.nonNull(model);
        Preconditions.nonNull(quantity);

        this.model = model;
        this.quantity = quantity;
    }

    /**
     * Protected no-args constructor for JPA.
     */
    protected DroneModelEntry() {}


    public static DroneModelEntry valueOf(DroneModel droneModel, int quantity) {
        return new DroneModelEntry(droneModel, ShowDroneQtd.valueOf(quantity));
    }


    /**
     * Returns the name of the associated drone model.
     *
     * @return the drone model name
     */
    public String droneModel() {
        return model.getName();
    }

    /**
     * Returns the quantity of drones for the associated model.
     *
     * @return the quantity value
     */
    public int quantity() {
        return quantity.value();
    }

    /**
     * Provides a string representation of the drone model entry.
     *
     * @return formatted string with model and quantity
     */
    @Override
    public String toString() {
        return "Drone Model: " + droneModel() + "\nQuantity: " + quantity.value();
    }

    /**
     * Determines whether this object is the same as another domain entity.
     *
     * @param other another object
     * @return {@code true} if both represent the same entity
     */
    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    /**
     * Returns the unique identity of this entry.
     *
     * @return the ID
     */
    @Override
    public Long identity() {
        return this.id;
    }

}
