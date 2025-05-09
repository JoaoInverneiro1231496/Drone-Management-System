package shodrone.customerManagement.domain;

import eapli.framework.infrastructure.authz.domain.model.NilPasswordPolicy;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.Address;
import shodrone.userManagement.domain.ShodroneRoles;
import shodrone.userManagement.domain.ShodroneUser;
import shodrone.userManagement.domain.ShodroneUserFactory;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CustomerBuilderTest {
    private String name;
    private String address;
    private String vat;
    private CustomerMembership membership;
    private ShodroneUser user;
    private String representativePosition;

    private static ShodroneUser getDummyShodroneUser(final String email, final String phoneNumber) {
        final SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        final SystemUser systemUser = userBuilder.withEmailAsUsername(email).withName("FirstName", "LastName")
                .withPassword("Password1").withRoles(ShodroneRoles.CUSTOMER).build();

        return ShodroneUserFactory.makeUser(systemUser, phoneNumber);
    }

    @BeforeEach
    void setUp() {
        name = "Customer Name";
        address = "123 Drone Street";
        vat = "PT123456789";
        membership = CustomerMembership.REGULAR;
        user = getDummyShodroneUser("email@example.com", "+351912345678");
        representativePosition = "Manager";
    }

    @Test
    void buildCustomerWithMinimalFields() {
        Customer customer = new CustomerBuilder()
                .withName(name)
                .withAddress(address)
                .withVAT(vat)
                .withMembership(membership)
                .build();

        assertEquals(CustomerName.valueOf(name), customer.name());
        assertEquals(Address.valueOf(address), customer.address());
        assertEquals(VATNumber.valueOf(vat), customer.identity());
        assertEquals(membership, customer.membership());
        assertTrue(customer.representatives().isEmpty());
    }

    @Test
    void buildCustomerWithRepresentative() {
        Customer customer = new CustomerBuilder()
                .withName(name)
                .withAddress(address)
                .withVAT(vat)
                .withMembership(membership)
                .withRepresentative(user, representativePosition)
                .build();

        assertEquals(1, customer.representatives().size());
    }

    @Test
    void buildCustomerWithMultipleRepresentative() {
        ShodroneUser user2 = getDummyShodroneUser("email2@example.com", "+351987654321");
        Customer customer = new CustomerBuilder()
                .withName(name)
                .withAddress(address)
                .withVAT(vat)
                .withMembership(membership)
                .withRepresentative(user, "Manager")
                .withRepresentative(user2, "Assistant")
                .build();

        assertEquals(2, customer.representatives().size());
    }

    @Test
    void buildCustomerWithDirectRepresentative() {
        Representative rep = RepresentativeFactory.makeRepresentative(user, representativePosition);
        Customer customer = new CustomerBuilder()
                .withName(name)
                .withAddress(address)
                .withVAT(vat)
                .withMembership(membership)
                .withRepresentative(rep)
                .build();

        assertEquals(1, customer.representatives().size());
        assertTrue(customer.representatives().contains(rep));
    }

    @Test
    void buildCustomerWithRepeatedRepresentativeShouldFail() {
        Representative rep = RepresentativeFactory.makeRepresentative(user, representativePosition);
        Customer customer = new CustomerBuilder()
                .withName(name)
                .withAddress(address)
                .withVAT(vat)
                .withMembership(membership)
                .withRepresentative(rep)
                .withRepresentative(rep)
                .build();

        assertEquals(1, customer.representatives().size());
        assertTrue(customer.representatives().contains(rep));
    }

    @Test
    void buildCustomerWithMultipleRepresentatives() {
        Representative rep1 = RepresentativeFactory.makeRepresentative(user, representativePosition);
        Representative rep2 = RepresentativeFactory.makeRepresentative(
                getDummyShodroneUser("email2@example.com", "+351912345678"),
                representativePosition
        );

        Customer customer = new CustomerBuilder()
                .withName(name)
                .withAddress(address)
                .withVAT(vat)
                .withMembership(membership)
                .withRepresentatives(Set.of(rep1, rep2))
                .build();

        assertEquals(2, customer.representatives().size());
    }

    @Test
    void buildShouldThrowIfMandatoryFieldsMissing() {
        CustomerBuilder builder = new CustomerBuilder();

        assertThrows(IllegalArgumentException.class, builder::build);

        // Setting name only
        assertThrows(IllegalArgumentException.class, () ->
                builder.withName(name).build()
        );

        // Setting name and address
        assertThrows(IllegalArgumentException.class, () ->
                builder.withName(name)
                        .withAddress(address)
                        .build()
        );

        // Setting name, address, VAT
        assertThrows(IllegalArgumentException.class, () ->
                builder.withName(name)
                        .withAddress(address)
                        .withVAT(vat)
                        .build()
        );
    }

    @Test
    void withNameObject() {
        CustomerName customerName = CustomerName.valueOf(name);

        Customer customer = new CustomerBuilder()
                .withName(customerName)
                .withAddress(address)
                .withVAT(vat)
                .withMembership(membership)
                .build();

        assertEquals(customerName, customer.name());
    }

    @Test
    void withNameNullShouldThrow() {
        CustomerBuilder builder = new CustomerBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withName((CustomerName) null));
    }

    @Test
    void withAddressObject() {
        Address addr = Address.valueOf(address);

        Customer customer = new CustomerBuilder()
                .withName(name)
                .withAddress(addr)
                .withVAT(vat)
                .withMembership(membership)
                .build();

        assertEquals(addr, customer.address());
    }

    @Test
    void withAddressNullShouldThrow() {
        CustomerBuilder builder = new CustomerBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withAddress((Address) null));
    }

    @Test
    void withVATObject() {
        VATNumber vatNumber = VATNumber.valueOf(vat);

        Customer customer = new CustomerBuilder()
                .withName(name)
                .withAddress(address)
                .withVAT(vatNumber)
                .withMembership(membership)
                .build();

        assertEquals(vatNumber, customer.identity());
    }

    @Test
    void withVATNullShouldThrow() {
        CustomerBuilder builder = new CustomerBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withVAT((VATNumber) null));
    }

    @Test
    void withMembershipNullShouldThrow() {
        CustomerBuilder builder = new CustomerBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withMembership(null));
    }

    @Test
    void withRepresentativeNullShouldThrow() {
        CustomerBuilder builder = new CustomerBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withRepresentative(null));
    }

    @Test
    void withRepresentativeNullUserShouldThrow() {
        CustomerBuilder builder = new CustomerBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withRepresentative(null, "Manager"));
    }

    @Test
    void withRepresentativeNullPositionShouldThrow() {
        CustomerBuilder builder = new CustomerBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withRepresentative(user, null));
    }

    @Test
    void withRepresentativeEmptyPositionShouldThrow() {
        CustomerBuilder builder = new CustomerBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withRepresentative(user, ""));
    }

    @Test
    void withRepresentativesSetNullShouldThrow() {
        CustomerBuilder builder = new CustomerBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withRepresentatives(null));
    }

}