package shodrone.customerManagement.domain;

import eapli.framework.infrastructure.authz.domain.model.NilPasswordPolicy;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.Address;
import shodrone.userManagement.domain.ShodroneRoles;
import shodrone.userManagement.domain.ShodroneUserFactory;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {
    private CustomerName name;
    private Address address;
    private VATNumber vat;
    private CustomerMembership membership;
    private String email;
    private Representative representative;

    @BeforeEach
    void setUp() {
        name = CustomerName.valueOf("Customer Name");
        address = Address.valueOf("123 Drone Street");
        vat = VATNumber.valueOf("PT123456789");
        membership = CustomerMembership.REGULAR;

        email = "email@example.com";
        final SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        final SystemUser systemUser = userBuilder.withEmailAsUsername(email).withName("FirstName", "LastName")
                .withPassword("Password1").withRoles(ShodroneRoles.CUSTOMER).build();

        representative = RepresentativeFactory.makeRepresentative(
                ShodroneUserFactory.makeUser(systemUser, "+351912345678"),
                "Manager"
        );
    }

    @Test
    void customerShouldBeCreatedWithBasicConstructor() {
        Customer customer = new Customer(name, address, vat, membership);

        assertEquals(name, customer.name());
        assertEquals(address, customer.address());
        assertEquals(vat, customer.identity());
        assertEquals(membership, customer.membership());
        assertEquals(CustomerStatus.CREATED, customer.status()); // Check if the customer has the "created" status by default
        assertTrue(customer.representatives().isEmpty());
    }

    @Test
    void customerShouldBeCreatedWithRepresentatives() {
        Set<Representative> reps = Set.of(representative);
        Customer customer = new Customer(name, address, vat, membership, reps);

        assertEquals(1, customer.representatives().size());
        assertTrue(customer.representatives().contains(representative));
    }

    @Test
    void constructorShouldThrowOnNullParameters() {
        assertThrows(IllegalArgumentException.class, () -> new Customer(null, address, vat, membership));
        assertThrows(IllegalArgumentException.class, () -> new Customer(name, null, vat, membership));
        assertThrows(IllegalArgumentException.class, () -> new Customer(name, address, null, membership));
        assertThrows(IllegalArgumentException.class, () -> new Customer(name, address, vat, null));
    }

    @Test
    void constructorWithRepsShouldThrowIfNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Customer(name, address, vat, membership, null);
        });
    }

    @Test
    void addRepresentativeShouldSucceed() {
        Customer customer = new Customer(name, address, vat, membership);
        customer.addRepresentative(representative);

        assertEquals(1, customer.representatives().size());
    }

    @Test
    void addRepresentativeShouldFailOnRepeatedRepresentative() {
        Customer customer = new Customer(name, address, vat, membership);
        customer.addRepresentative(representative);
        customer.addRepresentative(representative);

        assertEquals(1, customer.representatives().size());
    }

    @Test
    void addRepresentativeShouldThrowOnNull() {
        Customer customer = new Customer(name, address, vat, membership);
        assertThrows(IllegalArgumentException.class, () -> customer.addRepresentative(null));
    }

    @Test
    void sameAsShouldReturnTrueForSameIdentity() {
        Customer customer1 = new Customer(name, address, vat, membership);
        Customer customer2 = new Customer(name, address, vat, membership);
        assertTrue(customer1.sameAs(customer2));
    }

    @Test
    void sameAsShouldReturnFalseForDifferentIdentity() {
        VATNumber vat2 = VATNumber.valueOf("PT000000000");
        Customer customer1 = new Customer(name, address, vat, membership);
        Customer customer2 = new Customer(name, address, vat2, membership);
        assertFalse(customer1.sameAs(customer2));
    }

    @Test
    void hasRepresentativeReturnsTrueWhenRepresentativeIsSet() {
        Customer customer = new Customer(name, address, vat, membership);
        customer.addRepresentative(representative);
        assertTrue(customer.hasRepresentative(email));
    }

    @Test
    void hasRepresentativeReturnsTrueWhenMultipleRepresentativeIsSet() {
        final SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        final SystemUser systemUser = userBuilder.withEmailAsUsername("different@email.com").withName("FirstName", "LastName")
                .withPassword("Password1").withRoles(ShodroneRoles.CUSTOMER).build();

        Representative newRepresentative = RepresentativeFactory.makeRepresentative(
                ShodroneUserFactory.makeUser(systemUser, "+351912345678"),
                "Manager"
        );

        Customer customer = new Customer(name, address, vat, membership);
        customer.addRepresentative(representative);
        customer.addRepresentative(newRepresentative);
        assertTrue(customer.hasRepresentative(email));
    }

    @Test
    void hasRepresentativeReturnsFalseWhenRepresentativeIsNotSet() {
        Customer customer = new Customer(name, address, vat, membership);
        assertFalse(customer.hasRepresentative(email));
    }

    @Test
    void hasRepresentativeReturnsFalseWhenNoValidRepresentativeIsSet() {
        final SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        final SystemUser systemUser = userBuilder.withEmailAsUsername("different@email.com").withName("FirstName", "LastName")
                .withPassword("Password1").withRoles(ShodroneRoles.CUSTOMER).build();

        Representative newRepresentative = RepresentativeFactory.makeRepresentative(
                ShodroneUserFactory.makeUser(systemUser, "+351912345678"),
                "Manager"
        );

        Customer customer = new Customer(name, address, vat, membership);
        customer.addRepresentative(newRepresentative);
        assertFalse(customer.hasRepresentative(email));
    }

}