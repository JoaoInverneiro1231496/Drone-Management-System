package shodrone.showProposalManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class DroneType implements ValueObject {
    private static final long serialVersionUID = 1L;

    @Column(name = "type")
    private String type;

    protected DroneType(String type) {
        Preconditions.nonNull(type);
        this.type = type;
    }

    protected DroneType() {}

    /**
     * Creates a new {@code DroneType} instance.
     *
     * @param type the type value
     * @return a new {@code DroneType} instance
     */
    public static DroneType valueOf(String type) {
        Preconditions.nonNull(type);
        Preconditions.nonEmpty(type);
        return new DroneType(type);
    }

    /**
     * Returns a string representation of the type.
     *
     * @return the type
     */
    @Override
    public String toString() {
        return type;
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
        if (!(o instanceof DroneType)) return false;
        DroneType that = (DroneType) o;
        return this.type.equals(that.type);
    }

    /**
     * Returns the hash code for this type.
     *
     * @return the hash code based on the type value
     */
    @Override
    public int hashCode() {
        return this.type.hashCode();
    }
}
