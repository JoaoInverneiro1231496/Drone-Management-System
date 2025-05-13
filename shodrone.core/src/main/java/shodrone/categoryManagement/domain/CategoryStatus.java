package shodrone.categoryManagement.domain;

public enum CategoryStatus {
    /**
     * Category has been successfully created and is considered active.
     */
    ACTIVE("Active"),

    /**
     * Category has been inactivated by the Show Designer.
     */
    INACTIVE("Inactive"),;

    private final String description;

    CategoryStatus(String description) {
        this.description = description;
    }

    /**
     * Returns a description string of the category status.
     *
     * @return the status description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Checks if the category is in an active state.
     *
     * @return true if the status is {@code ACTIVE}, false otherwise
     */
    public boolean isActive() {
        return this == ACTIVE;
    }
}
