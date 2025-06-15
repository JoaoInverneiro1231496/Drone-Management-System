package shodrone.showProposalManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

/**
 * Represents the position of a figure within the context of a show proposal.
 * This class is embedded directly within the parent entity {@link FigureEntry}.
 * This is mapped to a the {@code position} column within the {@link FigureEntry}'s table.
 *
 * <p>
 * Each {@code FigurePosition} is a {@link ValueObject} that:
 * <ul>
 *   <li>Ensures a valid, non-null position value</li>
 * </ul>
 * </p>
 *
 */
@Embeddable
public class FigurePosition implements ValueObject {
    private static final long serialVersionUID = 1L;

    /** The position of the figure, stored as an integer. */
    @Column(name = "position")
    private int position;

    /**
     * Constructs a new {@code FigurePosition} with the specified position value.
     *
     * @param position the position value (cannot be null)
     * @throws NullPointerException if the position is null
     */
    protected FigurePosition(int position) {
        Preconditions.nonNull(position, "Position cannot be null");
        Preconditions.ensure(position >= 0, "Position cannot be negative");
        this.position = position;
    }

    /**
     * Protected no-args constructor for JPA.
     */
    protected FigurePosition() {}

    /**
     * Creates a new {@code FigurePosition} instance.
     *
     * @param position the position value
     * @return a new {@code FigurePosition} instance
     */
    public static FigurePosition valueOf(int position) {
        return new FigurePosition(position);
    }

    /**
     * Gets the position value.
     *
     * @return the position value as an integer
     */
    public int position() {
        return position;
    }

    /**
     * Returns a string representation of the position.
     *
     * @return the position value as a string
     */
    @Override
    public String toString() {
        return Integer.toString(position);
    }

    /**
     * Determines whether this object is the same as another domain entity.
     *
     * @param o another object
     * @return {@code true} if both represent the same entity
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FigurePosition)) return false;
        FigurePosition that = (FigurePosition) o;
        return this.position == that.position;
    }

    /**
     * Returns the hash code for this position.
     *
     * @return the hash code based on the position value
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(position);
    }
}