package shodrone.showProposalManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class FigurePosition implements ValueObject {
    private static final long serialVersionUID = 1L;

    @Column(name = "position")
    private int position;

    protected FigurePosition(int position) {
        Preconditions.nonNull(position, "Position cannot be null");
        this.position = position;
    }

    protected FigurePosition() {}

    public static FigurePosition valueOf(int position) {
        return new FigurePosition(position);
    }

    public int position() {
        return position;
    }

    /**
     * Returns the position as a string.
     *
     * @return the position
     */
    @Override
    public String toString() {
        return Integer.toString(position);
    }

    /**
     * Determines equality based on the position.
     *
     * @param o the object to compare
     * @return {@code true} if both objects have the same position value
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FigurePosition)) return false;
        FigurePosition that = (FigurePosition) o;
        return this.position == that.position;
    }

    /**
     * Returns a hash code based on the position.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(position);
    }
}
