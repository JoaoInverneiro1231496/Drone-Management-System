package shodrone.userManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.common.domain.PhoneNumber;

/**
 * The aggregate root representing a Shodrone User.
 * This entity contains the system user and their associated phone number.
 */
@Entity
public class ShodroneUser implements AggregateRoot<Long> {

    /**
     * The unique identifier for the Shodrone user (auto-generated).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The phone number associated with the Shodrone user.
     * This is embedded and should be unique to the user.
     */
    @Embedded
    @Column(name = "phone_number", length = 20, nullable = false)
    private PhoneNumber phoneNumber;

    /**
     * The system user associated with this Shodrone user.
     * Each Shodrone user is backed by exactly one system user.
     */
    @OneToOne(optional = false)
    private SystemUser systemUser;

    /**
     * Version field for optimistic locking.
     */
    @Version
    private Long version;

    /**
     * Constructor to create a ShodroneUser entity.
     *
     * @param systemUser the system user associated with the Shodrone user
     * @param phoneNumber the phone number of the Shodrone user
     * @throws IllegalArgumentException if either parameter is null
     */
    public ShodroneUser(final SystemUser systemUser, final PhoneNumber phoneNumber) {
        Preconditions.noneNull(systemUser, phoneNumber);
        this.systemUser = systemUser;
        this.phoneNumber = phoneNumber;
    }

    /**
     * Protected constructor for use by JPA only.
     */
    protected ShodroneUser() {
        // for ORM only
    }

    /**
     * Checks if another object is the same as this one, based on domain identity.
     *
     * @param other the object to compare
     * @return {@code true} if the object has the same identity, {@code false} otherwise
     */
    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    /**
     * Returns the identity of the Shodrone user.
     *
     * @return the unique ID of this Shodrone user
     */
    @Override
    public Long identity() {
        return this.id;
    }
}
