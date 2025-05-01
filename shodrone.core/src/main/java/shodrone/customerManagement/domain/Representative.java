package shodrone.customerManagement.domain;

import eapli.framework.domain.model.DomainEntities;
import eapli.framework.domain.model.DomainEntity;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;

/**
 * Entity that represents a customer's representative in the system.
 * A representative is a system user associated with a customer and holds a specific position.
 */
@Entity
public class Representative implements DomainEntity<Long> {

    /**
     * The unique identifier for the representative (auto-generated).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The position held by the representative (e.g., Manager, Director).
     */
    @Column(nullable = false)
    private RepresentativePosition position;

    /**
     * The system user associated with this representative.
     * Each representative is backed by exactly one system user.
     */
    @OneToOne(optional = false)
    private SystemUser systemUser;

    /**
     * The customer to whom this representative is assigned.
     */
    @ManyToOne(optional = false)
    private Customer customer;

    /**
     * Version field for optimistic locking.
     */
    @Version
    private Long version;

    /**
     * Constructs a new representative with the specified user and position.
     *
     * @param systemUser the system user representing the representative
     * @param position   the position held by the representative
     * @throws IllegalArgumentException if either parameter is null
     */
    public Representative(final SystemUser systemUser, final RepresentativePosition position) {
        Preconditions.noneNull(systemUser, position);
        this.systemUser = systemUser;
        this.position = position;
    }

    /**
     * Protected constructor for use by JPA only.
     */
    protected Representative() {
        // for ORM only
    }

    /**
     * Checks if another object is the same as this one, based on domain identity.
     *
     * @param other the object to compare
     * @return true if the same entity, false otherwise
     */
    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    /**
     * Returns the identity of the representative.
     *
     * @return the representative's ID
     */
    @Override
    public Long identity() {
        return this.id;
    }
}
