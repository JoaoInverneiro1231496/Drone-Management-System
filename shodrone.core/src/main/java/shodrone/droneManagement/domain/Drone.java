package shodrone.droneManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.droneModelManagement.domain.DroneModel;

/**
 * Represents a Drone entity as an Aggregate Root in the domain model.
 * <p>
 * Each drone is uniquely identified by a {@link DroneSerialNumber} and is associated with a specific
 * {@link DroneModel} and a current {@link DroneStatus}.
 * </p>
 *
 * <p>
 * This class ensures the integrity of drone data by validating that all attributes are non-null at construction.
 * </p>
 */
@Entity
@Table(
        name = "T_DRONE"
)
public class Drone implements AggregateRoot<DroneSerialNumber> {

    @EmbeddedId
    private DroneSerialNumber serialNumber;

    @Embedded
    private DroneStatus status;


    @ManyToOne
    @JoinColumn(name = "drone_model_id")
    private DroneModel droneModel;


    /**
     * Constructs a {@code Drone} with the given serial number, status, and model.
     *
     * @param serialNumber the unique serial number of the drone
     * @param status       the current status of the drone
     * @param droneModel   the model associated with this drone
     * @throws IllegalArgumentException if any parameter is null
     */
    public Drone(DroneSerialNumber serialNumber, DroneStatus status, DroneModel droneModel) {
        Preconditions.noneNull(serialNumber, status, droneModel);

        this.serialNumber = serialNumber;
        this.status = status;
        this.droneModel = droneModel;
    }

    /**
     * Protected no-args constructor required by JPA.
     */
    protected Drone() {}

    /**
     * Returns the string representation of the drone's serial number.
     *
     * @return the serial number as a string
     */
    public String getSerialNumber() {
        return serialNumber.toString();
    }

    /**
     * Returns the string representation of the drone's status.
     *
     * @return the drone status as a string
     */
    public String getStatus() {
        return status.getStatus();
    }

    /**
     * Returns the string representation of the drone's model.
     *
     * @return the drone model as a string
     */
    public String getDroneModel() {
        return droneModel.toString();
    }

    /**
     * Compares this drone to another object for equality based on domain identity.
     *
     * @param other the other object to compare
     * @return {@code true} if both objects represent the same domain entity, {@code false} otherwise
     */
    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    /**
     * Returns the identity of this drone, which is its serial number.
     *
     * @return the serial number
     */
    @Override
    public DroneSerialNumber identity() {
        return serialNumber;
    }
}
