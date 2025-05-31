package shodrone.customerManagement.domain;

import eapli.framework.domain.model.DomainFactory;
import eapli.framework.validations.Preconditions;
import shodrone.common.domain.Address;
import shodrone.userManagement.domain.ShodroneUser;

import java.util.HashSet;
import java.util.Set;

/**
 * Builder class for creating {@link Customer} instances.
 */
public class CustomerBuilder implements DomainFactory<Customer> {
    private CustomerName name;
    private Address address;
    private VATNumber vat;
    private CustomerMembership membership;
    private Set<Representative> representatives = new HashSet<>();

    /**
     * Adds a {@link Representative} to the customer being built using a ShodroneUser
     * and a string representation of the representative's position.
     *
     * @param shodroneUser the user associated with the representative
     * @param position the representative's position (must match a valid enum value)
     * @return the current {@code CustomerBuilder} instance
     */
    public CustomerBuilder withRepresentative(ShodroneUser shodroneUser, String position) {
        Representative representative = RepresentativeFactory.makeRepresentative(shodroneUser, position);
        this.representatives.add(representative);
        return this;
    }

    /**
     * Adds an existing {@link Representative} to the customer.
     *
     * @param representative the representative to add
     * @return the current {@code CustomerBuilder} instance
     */
    public CustomerBuilder withRepresentative(Representative representative) {
        Preconditions.nonNull(representative);
        this.representatives.add(representative);
        return this;
    }

    /**
     * Adds a set of representatives to the customer.
     *
     * @param representatives the set of representatives
     * @return the current {@code CustomerBuilder} instance
     */
    public CustomerBuilder withRepresentatives(Set<Representative> representatives) {
        Preconditions.nonNull(representatives);
        this.representatives.addAll(representatives);
        return this;
    }

    /**
     * Sets the customer's name from a raw string.
     *
     * @param name the customer's name as a string
     * @return the current {@code CustomerBuilder} instance
     */
    public CustomerBuilder withName(String name) {
        this.name = CustomerName.valueOf(name);
        return this;
    }

    /**
     * Sets the customer's name from a {@link CustomerName} object.
     *
     * @param name the {@code CustomerName} object
     * @return the current {@code CustomerBuilder} instance
     */
    public CustomerBuilder withName(CustomerName name) {
        Preconditions.nonNull(name);
        this.name = name;
        return this;
    }

    /**
     * Sets the customer's address from a raw string.
     *
     * @param address the customer's address as a string
     * @return the current {@code CustomerBuilder} instance
     */
    public CustomerBuilder withAddress(String address) {
        this.address = Address.valueOf(address);
        return this;
    }

    /**
     * Sets the customer's address from an {@link Address} object.
     *
     * @param address the {@code Address} object
     * @return the current {@code CustomerBuilder} instance
     */
    public CustomerBuilder withAddress(Address address) {
        Preconditions.nonNull(address);
        this.address = address;
        return this;
    }

    /**
     * Sets the customer's VAT number from a string.
     *
     * @param vatNumber the VAT number string
     * @return the current {@code CustomerBuilder} instance
     */
    public CustomerBuilder withVAT(String vatNumber) {
        this.vat = VATNumber.valueOf(vatNumber);
        return this;
    }

    /**
     * Sets the customer's VAT number from a {@link VATNumber} object.
     *
     * @param vatNumber the {@code VATNumber} object
     * @return the current {@code CustomerBuilder} instance
     */
    public CustomerBuilder withVAT(VATNumber vatNumber) {
        Preconditions.nonNull(vatNumber);
        this.vat = vatNumber;
        return this;
    }

    /**
     * Sets the customer's membership type.
     *
     * @param membership the customer's membership
     * @return the current {@code CustomerBuilder} instance
     */
    public CustomerBuilder withMembership(CustomerMembership membership) {
        Preconditions.nonNull(membership);
        this.membership = membership;
        return this;
    }

    /**
     * Resets the builder's internal state, clearing all previously set fields.
     *
     * @return this {@code CustomerBuilder} instance for method chaining
     */
    public CustomerBuilder reset() {
        this.name = null;
        this.address = null;
        this.vat = null;
        this.membership = null;
        this.representatives.clear();
        return this;
    }

    /**
     * Builds a {@link Customer} instance using the provided builder fields.
     * <p>
     * If no representatives are specified, a Customer is created without them.
     * Otherwise, a Customer with the specified representatives is created.
     *
     * @return a new {@code Customer} instance with or without representatives
     */
    @Override
    public Customer build() {
        if(this.representatives.isEmpty()) return new Customer(this.name, this.address, this.vat, this.membership);
        return new Customer(this.name, this.address, this.vat, this.membership, this.representatives);
    }
}
