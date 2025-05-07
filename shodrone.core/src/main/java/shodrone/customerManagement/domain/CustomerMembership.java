package shodrone.customerManagement.domain;

/**
 * Represents the membership level of a customer.
 * Membership levels may be used to define different benefits or access privileges.
 */
public enum CustomerMembership {

    /**
     * A standard customer with no special privileges.
     */
    REGULAR("Regular Customer"),

    /**
     * A high-priority customer with VIP privileges.
     */
    VIP("VIP Customer");

    private final String description;

    CustomerMembership(String description) {
        this.description = description;
    }

    /**
     * Returns a human-readable description of the membership level.
     *
     * @return the membership description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Checks if the customer is a VIP.
     *
     * @return true if the membership is {@code VIP}, false otherwise
     */
    public boolean isVip() {
        return this == VIP;
    }

    /**
     * Checks if the customer is a regular member.
     *
     * @return true if the membership is {@code REGULAR}, false otherwise
     */
    public boolean isRegular() {
        return this == REGULAR;
    }

    /**
     * Returns a human-readable description of the membership level.
     *
     * @return the membership description
     */
    @Override
    public String toString() {
        return getDescription();
    }
}
