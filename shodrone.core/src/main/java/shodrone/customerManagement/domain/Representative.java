package shodrone.customerManagement.domain;

import eapli.framework.domain.model.DomainEntity;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.userManagement.domain.ShodroneUser;

/**
 * Entity that represents a customer's representative in the system.
 * A representative is a system user associated with a customer and holds a specific position.
 */
@Entity
@Table(
        name = "T_REPRESENTATIVE"
)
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
    @Embedded
    private RepresentativePosition position;

    /**
     * The shodrone user associated with this representative.
     * Each representative is backed by exactly one shodrone user.
     */
    @OneToOne(optional = false)
    private ShodroneUser shodroneUser;

    /**
     * Version field for optimistic locking.
     */
    @Version
    private Long version;

    /**
     * Constructs a new representative with the specified user and position.
     *
     * @param shodroneUser the shodrone user representing the representative
     * @param position     the position held by the representative
     * @throws IllegalArgumentException if either parameter is null
     */
    public Representative(final ShodroneUser shodroneUser, final RepresentativePosition position) {
        Preconditions.noneNull(shodroneUser, position);
        this.shodroneUser = shodroneUser;
        this.position = position;
    }

    /**
     * Protected constructor for use by JPA only.
     */
    protected Representative() {
        // for ORM only
    }

    /**
     * Retrieves the position of this Representative.
     *
     * @return the {@link RepresentativePosition} instance
     */
    public RepresentativePosition position() {
        return this.position;
    }

    /**
     * Retrieves the Shodrone user associated with this Representative.
     *
     * @return the {@link ShodroneUser} instance
     */
    public ShodroneUser shodroneUser() {
        return this.shodroneUser;
    }

    /**
     * Checks if the representative has a specific email.
     *
     * @param email the email to check
     * @return {@code true} if it has the email, {@code false} otherwise
     */
    public boolean hasEmail(String email) {
        return shodroneUser.email().equals(email);
    }

    /**
     * Checks if another object is the same as this one, based on domain identity.
     *
     * @param other the object to compare
     * @return true if the same entity, false otherwise
     */
    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof Representative)) return false;
        return this.shodroneUser.equals(((Representative) other).shodroneUser);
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
