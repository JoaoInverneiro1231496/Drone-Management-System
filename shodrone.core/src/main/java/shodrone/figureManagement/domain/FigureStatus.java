package shodrone.figureManagement.domain;

public enum FigureStatus {

    /**
     * Figure has been successfully created and is considered active.
     */
    ACTIVE("Active"),

    /**
     * Figure has been decommissioned by the Show Designer.
     */
    DECOMMISSIONED("Decommissioned"),;

    private final String description;

    FigureStatus(String description) {
        this.description = description;
    }

    /**
     * Returns a description string of the figure status.
     *
     * @return the status description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Checks if the figure is in an active state.
     *
     * @return true if the status is {@code ACTIVE}, false otherwise
     */
    public boolean isActive() {
        return this == ACTIVE;
    }

    /**
     * Checks if the customer has been decommissioned.
     *
     * @return true if the status is {@code DECOMMISSIONED}, false otherwise
     */
    public boolean isDecommissioned() {
        return this == DECOMMISSIONED;
    }

}
