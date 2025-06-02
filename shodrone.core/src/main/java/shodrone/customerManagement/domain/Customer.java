package shodrone.customerManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.common.domain.Address;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents a customer in the system.
 * <p>
 * This aggregate root includes the customer's identity (VAT number),
 * name, address, membership type, status, and associated legal representatives.
 * <p>
 * The entity is versioned for optimistic locking and supports identity-based equality.
 */
@Entity
@Table(
        name = "T_CUSTOMER"
)
public class Customer implements AggregateRoot<VATNumber> {

    /**
     * The customer's unique VAT number (serves as the primary key).
     */
    @EmbeddedId
    private VATNumber vat;

    /**
     * The name of the customer. Cannot be null.
     */
    @Embedded
    private CustomerName name;

    /**
     * The address of the customer. Cannot be null.
     */
    @Embedded
    private Address address;

    /**
     * The membership level of the customer (e.g., REGULAR, VIP).
     */
    @Enumerated(EnumType.STRING)
    private CustomerMembership membership;

    /**
     * The current status of the customer (e.g., CREATED, DELETED, INFRINGEMENT).
     */
    @Enumerated(EnumType.STRING)
    private CustomerStatus status;

    /**
     * The set of representatives associated with the customer.
     * <p>
     * Mapped by the {@code customer} field in the {@link Representative} entity.
     */
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "customer_id", nullable = false)
    private Set<Representative> representatives = new HashSet<>();

    /**
     * Version field for optimistic concurrency control.
     */
    @Version
    private Long version;

    /**
     * Constructs a new {@code Customer} with the provided details.
     *
     * @param name       the customer's name
     * @param address    the customer's address
     * @param vatNumber  the customer's VAT number
     * @param membership the customer's membership level
     * @throws IllegalArgumentException if any parameter is null
     */
    public Customer(CustomerName name, Address address, VATNumber vatNumber, CustomerMembership membership) {
        Preconditions.noneNull(name, address,vatNumber, membership);
        this.vat = vatNumber;
        this.name = name;
        this.address = address;
        this.membership = membership;

        this.status = CustomerStatus.CREATED;
    }

    /**
     * Constructs a new {@code Customer} with an initial representative.
     *
     * @param name          the customer's name
     * @param address       the customer's address
     * @param vatNumber     the customer's VAT number
     * @param membership    the customer's membership level
     * @param representatives the customer's representatives
     * @throws IllegalArgumentException if any parameter is null
     */
    public Customer(CustomerName name, Address address, VATNumber vatNumber, CustomerMembership membership, Set<Representative> representatives) {
        this(name, address, vatNumber, membership);
        Preconditions.nonNull(representatives);
        this.representatives.addAll(representatives);
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected Customer() {
        // for ORM only
    }

    /**
     * Retrieves the name of this Customer.
     *
     * @return the {@link CustomerName} instance
     */
    public CustomerName name() {
        return this.name;
    }

    /**
     * Retrieves the address of this Customer.
     *
     * @return the {@link Address} instance
     */
    public Address address() {
        return this.address;
    }

    /**
     * Retrieves the membership of this Customer.
     *
     * @return the {@link CustomerMembership} instance
     */
    public CustomerMembership membership() {
        return this.membership;
    }

    /**
     * Retrieves the status of this Customer.
     *
     * @return the {@link CustomerStatus} instance
     */
    public CustomerStatus status() {
        return this.status;
    }

    /**
     * Returns an immutable copy of the customer's representatives.
     *
     * @return the set of representatives
     */
    public Set<Representative> representatives() {
        return Set.copyOf(this.representatives);
    }

    /**
     * Adds a {@link Representative} to the customer
     *
     * @param representative the customer's representatives
     * @throws IllegalArgumentException if the representative is null
     */
    public void addRepresentative(Representative representative) {
        Preconditions.nonNull(representative);
        representatives.add(representative);
    }

    /**
     * Checks if a customer as a representative through the representative's email.
     *
     * @param email the representative's email to check
     * @return {@code true} if it has the representative, {@code false} otherwise
     */
    public boolean hasRepresentative(String email) {
        // Go through all the representatives
        for(Representative representative : representatives) {
            if(representative.hasEmail(email)) return true;
        }
        return false;
    }

    /**
     * Compares this customer to another domain object by identity.
     *
     * @param other the object to compare
     * @return {@code true} if the objects have the same identity
     */
    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    /**
     * Returns the VAT number used as this customer's identity.
     *
     * @return the VAT number
     */
    @Override
    public VATNumber identity() {
        return this.vat;
    }
}
