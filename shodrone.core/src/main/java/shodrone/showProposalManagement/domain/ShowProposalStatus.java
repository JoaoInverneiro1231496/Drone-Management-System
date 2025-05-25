package shodrone.showProposalManagement.domain;

/**
 * Possible statuses a show proposal can have throughout its lifecycle.
 * Each status includes a human-readable description and can be queried for specific state checks.
 */
public enum ShowProposalStatus {

    /**
     * Show proposal is created and awaiting treatment.
     */
    OPEN("Show proposal is open and to be treated"),

    /**
     * Show proposal has been sent to the customer.
     */
    SENT("Show proposal is sent to the customer"),

    /**
     * Show proposal is undergoing internal testing or validation.
     */
    TESTING("Show proposal is being tested"),

    /**
     * Show proposal has been accepted by the customer.
     */
    ACCEPTED("Show proposal is accepted"),

    /**
     * Show proposal has been rejected by the customer.
     */
    DECLINED("Show proposal is declined"),

    /**
     * Show proposal is closed or cancelled and is no longer active.
     */
    CLOSED("Show proposal is closed or cancelled");

    private final String description;

    ShowProposalStatus(String description) {
        this.description = description;
    }

    /**
     * Returns the human-readable description of the status.
     *
     * @return a description of the status
     */
    public String getDescription() {
        return description;
    }

    /**
     * Checks if the status is {@code OPEN}.
     *
     * @return {@code true} if the proposal is open, {@code false} otherwise
     */
    public boolean isOpen() {
        return this == OPEN;
    }

    /**
     * Checks if the status is {@code SENT}.
     *
     * @return {@code true} if the proposal was sent to the customer, {@code false} otherwise
     */
    public boolean isSent() {
        return this == SENT;
    }

    /**
     * Checks if the status is {@code CLOSED}.
     *
     * @return {@code true} if the proposal is closed or cancelled, {@code false} otherwise
     */
    public boolean isClosed() {
        return this == CLOSED;
    }

    /**
     * Checks if the status is {@code TESTING}.
     *
     * @return {@code true} if the proposal is in testing, {@code false} otherwise
     */
    public boolean isTesting() {
        return this == TESTING;
    }

    /**
     * Checks if the status is {@code ACCEPTED}.
     *
     * @return {@code true} if the proposal is accepted, {@code false} otherwise
     */
    public boolean isAccepted() {
        return this == ACCEPTED;
    }

    /**
     * Checks if the status is {@code DECLINED}.
     *
     * @return {@code true} if the proposal is declined, {@code false} otherwise
     */
    public boolean isDeclined() {
        return this == DECLINED;
    }
}
