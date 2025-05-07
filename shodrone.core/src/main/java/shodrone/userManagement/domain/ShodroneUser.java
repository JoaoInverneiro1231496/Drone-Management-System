package shodrone.userManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.common.domain.PhoneNumber;

/**
 * Domain entity representing a Shodrone user, which wraps a {@link SystemUser}
 * and includes domain-specific data such as a phone number.
 */
@Entity
@Table(
        name = "T_SHODRONEUSER"
)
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
     * Checks if the user has the specified phone number.
     *
     * @param phoneNumber the phone number string to check
     * @return {@code true} if the stored phone number matches the input; {@code false} otherwise
     */
    public boolean hasPhoneNumber(String phoneNumber) {
        return phoneNumber != null && this.phoneNumber.toString().equals(phoneNumber);
    }

    /**
     * Checks if the user has the specified phone number.
     *
     * @param phoneNumber the phone number to check
     * @return {@code true} if the stored phone number matches the input; {@code false} otherwise
     */
    public boolean hasPhoneNumber(PhoneNumber phoneNumber) {
        return this.phoneNumber.equals(phoneNumber);
    }

    /**
     * Checks whether the given system user is associated with this Shodrone user.
     *
     * @param systemUser the system user to compare
     * @return {@code true} if the given system user is the same as the associated one
     */
    public boolean isSystemUser(SystemUser systemUser) {
        return this.systemUser.equals(systemUser);
    }

    /**
     * Compares this Shodrone user to another for equality based on the system user.
     *
     * @param other the other object to compare
     * @return {@code true} if the system users are the same; {@code false} otherwise
     */
    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof ShodroneUser)) return false;
        return this.systemUser.equals(((ShodroneUser) other).systemUser);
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
