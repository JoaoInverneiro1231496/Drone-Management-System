package shodrone.customerManagement.domain;

/**
 * Represents the current status of a customer in the system.
 * Each status has an associated description and utility methods
 * to determine its state.
 */
public enum CustomerStatus {

    /**
     * Customer has been successfully created and is considered active.
     */
    CREATED("Customer is active and created"),

    /**
     * Customer has committed a violation or is under some form of restriction.
     */
    INFRINGEMENT("Customer has an infringement status"),

    /**
     * Customer has been logically removed or deactivated from the system.
     */
    DELETED("Customer has been deleted");

    private final String description;

    CustomerStatus(String description) {
        this.description = description;
    }

    /**
     * Returns a human-readable description of the customer status.
     *
     * @return the status description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Checks if the customer is in an active state.
     *
     * @return true if the status is {@code CREATED}, false otherwise
     */
    public boolean isActive() {
        return this == CREATED;
    }

    /**
     * Checks if the customer has been deleted.
     *
     * @return true if the status is {@code DELETED}, false otherwise
     */
    public boolean isDeleted() {
        return this == DELETED;
    }

    /**
     * Checks if the customer is in a state of violation or restriction.
     *
     * @return true if the status is {@code INFRINGEMENT}, false otherwise
     */
    public boolean isInViolation() {
        return this == INFRINGEMENT;
    }
}
