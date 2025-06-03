package shodrone.droneModelManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;

/**
 * Represents a drone model in the system.
 * <p>
 * The {@code DroneModel} class is an aggregate root that encapsulates
 * the concept of a drone model, identified by a unique {@link ModelName}.
 * This entity is stored in the database table {@code T_DRONEMODEL}.
 * </p>
 *
 * <p>
 * Each drone model has a unique auto-generated identifier and an embedded
 * {@code ModelName} value object that enforces naming rules.
 * </p>
 */
@Entity
@Table(name = "T_DRONEMODEL")
public class DroneModel implements AggregateRoot<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The model name of the drone, encapsulated as a value object.
     */
    @Embedded
    private ModelName name;

    /**
     * Constructs a new {@code DroneModel} with the specified model name.
     *
     * @param name the name of the drone model
     * @throws IllegalArgumentException if the provided name is {@code null}
     */
    public DroneModel(ModelName name) {
        Preconditions.nonNull(name);
        this.name = name;
    }

    /**
     * Protected no-arg constructor required by JPA.
     */
    protected DroneModel() {}

    /**
     * Returns the model name of the drone.
     *
     * @return the model name
     */
    public String getName() {return name.toString();}

    /**
     * Compares this drone model with another object for equality.
     *
     * @param other the object to compare with
     * @return {@code true} if both objects represent the same entity, {@code false} otherwise
     */
    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    /**
     * Returns the unique identity of this drone model.
     *
     * @return the ID of the drone model
     */
    @Override
    public Long identity() {
        return id;
    }
}
