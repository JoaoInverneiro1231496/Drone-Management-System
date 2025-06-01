package shodrone.droneManagement.domain;

import eapli.framework.domain.model.DomainFactory;
import eapli.framework.validations.Preconditions;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.droneModelManagement.domain.ModelName;

/**
 * A builder for constructing instances of {@link Drone}.
 * <p>
 * This class follows the builder design pattern to incrementally create a Drone object
 * by specifying its serial number, model, and status in a readable and safe manner.
 * </p>
 *
 * <p>
 * All mandatory fields must be set before calling {@link #build()}.
 * </p>
 */
public class DroneBuilder implements DomainFactory<Drone> {

    private DroneSerialNumber serialNumber;

    private DroneStatus status;

    private DroneModel droneModel;

    /**
     * Sets the drone's serial number using a {@link DroneSerialNumber} object.
     *
     * @param serialNumber the serial number to assign
     * @return this builder instance
     * @throws IllegalArgumentException if {@code serialNumber} is null
     */
    public DroneBuilder withSerialNumber(DroneSerialNumber serialNumber) {
        Preconditions.nonNull(serialNumber);
        this.serialNumber = serialNumber;
        return this;
    }

    /**
     * Sets the drone's serial number using a string value.
     *
     * @param serialNumber the serial number string
     * @return this builder instance
     * @throws IllegalArgumentException if {@code serialNumber} is null or empty
     */
    public DroneBuilder withSerialNumber(String serialNumber) {
        Preconditions.nonEmpty(serialNumber);
        this.serialNumber = new DroneSerialNumber(serialNumber);
        return this;
    }

    /**
     * Sets the drone status to a default "created" status.
     *
     * @return this builder instance
     */
    public DroneBuilder withStatus() {
        this.status = new DroneStatus().createdStatus();
        return this;
    }

    /**
     * Sets the drone's model using a {@link DroneModel} object.
     *
     * @param droneModel the drone model to assign
     * @return this builder instance
     * @throws IllegalArgumentException if {@code droneModel} is null
     */
    public DroneBuilder withModel(DroneModel droneModel) {
        Preconditions.nonNull(droneModel);
        this.droneModel = droneModel;
        return this;
    }

    /**
     * Sets the drone's model using a model name string.
     *
     * @param droneModel the model name of the drone
     * @return this builder instance
     */
    public DroneBuilder withModel(String droneModel) {
        this.droneModel = new DroneModel(ModelName.valueOf(droneModel));
        return this;
    }

    /**
     * Constructs and returns a new {@link Drone} instance using the previously set fields.
     *
     * @return a new Drone instance
     * @throws IllegalArgumentException if any required fields are missing
     */
    @Override
    public Drone build() {
        return new Drone(this.serialNumber, this.status, this.droneModel);
    }
}
