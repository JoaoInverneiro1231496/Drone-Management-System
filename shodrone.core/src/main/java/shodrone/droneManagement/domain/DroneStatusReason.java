package shodrone.droneManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

/**
 * A value object that represents the reason for a drone's status.
 * <p>
 * This class encapsulates a descriptive message explaining the current
 * status of a drone (e.g., "Drone Created", "Drone In Maintenance").
 * </p>
 *
 * <p>
 * Ensures the reason is never empty or null and provides convenient
 * factory methods for common status reasons.
 * </p>
 */
@Embeddable
public class DroneStatusReason implements ValueObject {
    private static final long serialVersionUID = 1L;

    @Column
    private String reason;

    /**
     * Creates a new {@code DroneStatusReason} with the given non-empty reason.
     *
     * @param reason the reason string
     * @throws IllegalArgumentException if the reason is empty or null
     */
    public DroneStatusReason(String reason) {
        Preconditions.nonEmpty(reason);

        this.reason = reason;
    }

    /**
     * Protected no-argument constructor for JPA.
     */
    protected DroneStatusReason() {}

    /**
     * Static factory method for creating a {@code DroneStatusReason}.
     *
     * @param reason the reason string
     * @return a new {@code DroneStatusReason} instance
     */
    public static DroneStatusReason valueOf(String reason) {return new DroneStatusReason(reason);}

    /**
     * Predefined reason for when a drone is initially created.
     *
     * @return a {@code DroneStatusReason} with the message "Drone Created"
     */
    public static DroneStatusReason createdDrone(){
        return new DroneStatusReason("Drone Created");
    }

    /**
     * Predefined reason for when a drone is in maintenance.
     *
     * @return a {@code DroneStatusReason} with the message "Drone In Maintenance"
     */
    public static DroneStatusReason inMaintenanceDrone(){
        return new DroneStatusReason("Drone In Maintenance");
    }

    /**
     * Retrieves the reason string.
     *
     * @return the reason
     */
    public String getReason() {return reason;}

    /**
     * Equality is based on the {@code reason} string.
     *
     * @param o the object to compare
     * @return {@code true} if both instances have the same reason
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DroneStatusReason that = (DroneStatusReason) o;
        return Objects.equals(reason, that.reason);
    }

    /**
     * Computes the hash code based on the {@code reason} string.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(reason);
    }
}
