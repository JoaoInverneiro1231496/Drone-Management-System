package shodrone.showRequestManagement.domain;

/**
 * Enumeration representing the status of a drone show request.
 * <p>
 * Each status includes a human-readable description and utility methods
 * to check for specific states like {@code ACCEPTED}, {@code PENDING}, or {@code CANCELED}.
 */
public enum ShowRequestStatus {

    /**
     * The show request has been made and it's pending.
     */
    PENDING("The show request is pending"),

    /**
     * The show request has been canceled and will not proceed.
     */
    CANCELED("The show request has been canceled"),

    /**
     * A show proposal has been made and accepted so the show request was also accepted.
     */
    ACCEPTED("The show request has been accepted"),;


    private final String description;

    /**
     * Constructs a status with a descriptive message.
     *
     * @param description the human-readable description of the status
     */
    ShowRequestStatus(String description) {this.description = description;}

    /**
     * Checks if the status is {@code ACCEPTED}.
     *
     * @return {@code true} if the status is {@code ACCEPTED}, {@code false} otherwise
     */
    public boolean isAccepted() {return this == ACCEPTED;}

    /**
     * Checks if the status is {@code PENDING}.
     *
     * @return {@code true} if the status is {@code PENDING}, {@code false} otherwise
     */
    public boolean isPending() {return this == PENDING;}

    /**
     * Checks if the status is {@code CANCELED}.
     *
     * @return {@code true} if the status is {@code CANCELED}, {@code false} otherwise
     */
    public boolean isCanceled() {return this == CANCELED;}

    /**
     * Returns the description of this status.
     *
     * @return the human-readable description of the status
     */
    public String getDescription() {return description;}
}
