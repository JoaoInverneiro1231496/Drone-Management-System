package shodrone.droneManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;

import java.text.ParseException;
import java.util.Calendar;
import java.util.Objects;

enum DroneStatusEnum{
    ACTIVE,
    NOT_WORKING,
    IN_MAINTENANCE
}

/**
 * Represents the status of a drone as a value object.
 * <p>
 * This class encapsulates the status enum (e.g., ACTIVE, NOT_WORKING, IN_MAINTENANCE),
 * along with the status date and the reason for the status.
 * It provides factory-style methods for setting the drone to common statuses.
 * </p>
 *
 * <p>
 * It ensures all components of a status change (status type, date, reason) are valid and present.
 * </p>
 */
@Embeddable
public class DroneStatus implements ValueObject {
    private static final long serialVersionUID = 1L;

    @Embedded
    private DroneStatusEnum status;

    @Embedded
    private DroneStatusDate date;

    @Embedded
    private DroneStatusReason reason;

    /**
     * Constructs a new {@code DroneStatus} with the given date and reason.
     * The status enum must be set using one of the status methods (e.g., {@code createdStatus}).
     *
     * @param date   the date associated with the status
     * @param reason the reason for the status
     */
    public DroneStatus(DroneStatusDate date, DroneStatusReason reason) {
        Preconditions.nonNull(date);
        Preconditions.nonNull(reason);

        this.date = date;
        this.reason = reason;
    }

    /**
     * Protected no-argument constructor for JPA.
     */
    protected DroneStatus() {}

    /**
     * Sets the status to {@code ACTIVE} representing the drone creation.
     * Sets the current date as the start date.
     *
     * @return the same reason object
     */
    public DroneStatusReason createdStatus() {
        Preconditions.nonNull(reason);

        this.date = new DroneStatusDate(Calendar.getInstance(), null);
        this.reason = DroneStatusReason.createdDrone();
        this.status = DroneStatusEnum.ACTIVE;

        return reason;
    }

    /**
     * Sets the status to {@code IN_MAINTENANCE} with a start and end date.
     *
     * @param reason    the reason for maintenance
     * @param endDate   the end date as a string in dd/MM/yyyy format
     * @param startDate the start date as a string in dd/MM/yyyy format
     * @return the same reason object
     * @throws ParseException if the date strings are invalid
     */
    public DroneStatusReason inMaintenanceStatus(DroneStatusReason reason, String endDate, String startDate) throws ParseException {
        Preconditions.nonNull(reason);
        Preconditions.nonEmpty(endDate);
        Preconditions.nonEmpty(startDate);

        this.date = DroneStatusDate.withBothDates(startDate, endDate);
        this.reason = reason;
        this.status = DroneStatusEnum.IN_MAINTENANCE;

        return reason;
    }

    /**
     * Sets the status to {@code NOT_WORKING} with a single start date.
     *
     * @param reason    the reason for the failure
     * @param startDate the start date as a string in dd/MM/yyyy format
     * @return the same reason object
     * @throws ParseException if the date string is invalid
     */
    public DroneStatusReason NotWorkingStatus(DroneStatusReason reason, String startDate) throws ParseException {
        Preconditions.nonNull(reason);
        Preconditions.nonEmpty(startDate);

        this.date = DroneStatusDate.withStartDateOnly(startDate);
        this.reason = reason;
        this.status = DroneStatusEnum.NOT_WORKING;

        return reason;
    }

    /**
     * Retrieves the current status of the drone as a string.
     *
     * @return a string representation of the drone's status (e.g., "ACTIVE", "IN_MAINTENANCE", "NOT_WORKING")
     */
    public String getStatus() {
        return status.toString();
    }

    /**
     * Returns a string representation of the {@code DroneStatus} object.
     * <p>
     * This includes the status enum, status date, and the reason for the status.
     * It is primarily intended for debugging and logging purposes.
     * </p>
     *
     * @return a string representation of the current {@code DroneStatus}
     */
    @Override
    public String toString() {
        return "DroneStatus{" +
                "status=" + status +
                ", date=" + date +
                ", reason=" + reason +
                '}';
    }

    /**
     * Compares this drone status with another for equality based on status, date, and reason.
     *
     * @param o the other object to compare
     * @return true if both represent the same status
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DroneStatus that = (DroneStatus) o;
        return status == that.status && Objects.equals(date, that.date) && Objects.equals(reason, that.reason);
    }

    /**
     * Computes the hash code based on status, date, and reason.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(status, date, reason);
    }
}
