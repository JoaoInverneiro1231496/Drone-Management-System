package shodrone.droneManagement.domain;

/**
 * Enumeration representing the possible operational statuses of a drone.
 * <p>
 * Each status includes a human-readable description for display or logging purposes.
 * </p>
 */
public enum DroneStatusEnum {

    ACTIVE("Drone is Active"),

    NOT_WORKING("Drone is not Working"),

    IN_MAINTENANCE("Drone is in Maintenance");

    private final String description;

    DroneStatusEnum(String description) {this.description = description;}

    /**
     * Returns a human-readable description of the customer status.
     *
     * @return the status description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Checks whether the drone status is {@code ACTIVE}.
     *
     * @return {@code true} if the drone is active; otherwise, {@code false}
     */
    public boolean isActive() {return this == ACTIVE;}

    /**
     * Checks whether the drone status is {@code NOT_WORKING}.
     *
     * @return {@code true} if the drone is not working; otherwise, {@code false}
     */
    public boolean isWorking() {return this == NOT_WORKING;}

    /**
     * Checks whether the drone status is {@code IN_MAINTENANCE}.
     *
     * @return {@code true} if the drone is in maintenance; otherwise, {@code false}
     */
    public boolean isInMaintenance() {return this == IN_MAINTENANCE;}
}
