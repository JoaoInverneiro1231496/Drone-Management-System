package shodrone.showProposalManagement.domain;

/**
 * Possible statuses a show proposal can have throughout its lifecycle.
 * Each status includes a human-readable description and can be queried for specific state checks.
 */
public enum ShowProposalStatus {

    /**
     * Show proposal is created and awaiting treatment.
     */
    OPEN("Open"),

    /**
     * Show proposal has been sent to the customer.
     */
    SENT("Sent"),

    /**
     * Show proposal is undergoing internal testing or validation.
     */
    TESTED("Tested"),

    /**
     * Show proposal has been accepted by the customer.
     */
    ACCEPTED("Accepted"),

    /**
     * Show proposal has been accepted by the CRM Collaborator.
     */
    SCHEDULED("Scheduled"),

    /**
     * Show proposal has been rejected by the customer.
     */
    DECLINED("Declined"),

    /**
     * Show proposal is closed or cancelled and is no longer active.
     */
    CLOSED("Closed");

    private final String description;

    ShowProposalStatus(String description) {
        this.description = description;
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
     * Checks if the status is {@code TESTED}.
     *
     * @return {@code true} if the proposal is in tested, {@code false} otherwise
     */
    public boolean isTested() {
        return this == TESTED;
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
     * Checks if the status is {@code SCHEDULED}.
     *
     * @return {@code true} if the proposal is scheduled, {@code false} otherwise
     */
    public boolean isScheduled() {return  this == SCHEDULED;}

    /**
     * Checks if the status is {@code DECLINED}.
     *
     * @return {@code true} if the proposal is declined, {@code false} otherwise
     */
    public boolean isDeclined() {
        return this == DECLINED;
    }

    /**
     * Returns the human-readable description of the status.
     *
     * @return a description of the status
     */
    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return this.getDescription();
    }
}
