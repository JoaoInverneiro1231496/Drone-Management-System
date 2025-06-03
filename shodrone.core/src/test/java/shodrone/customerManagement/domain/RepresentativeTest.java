package shodrone.customerManagement.domain;

import eapli.framework.infrastructure.authz.domain.model.NilPasswordPolicy;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.PhoneNumber;
import shodrone.userManagement.domain.ShodroneRoles;
import shodrone.userManagement.domain.ShodroneUser;

import static org.junit.jupiter.api.Assertions.*;

class RepresentativeTest {
    private static PhoneNumber getDummyPhoneNumber() {
        return PhoneNumber.valueOf("+351912345678");
    }

    private static ShodroneUser getDummyShodroneUser(final String email, final PhoneNumber phoneNumber) {
        final SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        final SystemUser systemUser = userBuilder.withEmailAsUsername(email).withName("FirstName", "LastName")
                .withPassword("Password1").withRoles(ShodroneRoles.CUSTOMER).build();

        return new ShodroneUser(systemUser, phoneNumber);
    }

    private static ShodroneUser getDummyShodroneUser(final String email) {
        return getDummyShodroneUser(email, getDummyPhoneNumber());
    }

    @Test
    void createValidRepresentativeShouldSucceed() {
        ShodroneUser user = getDummyShodroneUser("email@example.com");
        RepresentativePosition position = RepresentativePosition.valueOf("Manager");

        Representative representative = new Representative(user, position);

        assertEquals(position, representative.position());
        assertEquals(user, representative.shodroneUser());
    }

    @Test
    void createRepresentativeWithNullUserShouldThrow() {
        RepresentativePosition position = RepresentativePosition.valueOf("Manager");

        assertThrows(IllegalArgumentException.class, () -> new Representative(null, position));
    }

    @Test
    void createRepresentativeWithNullPositionShouldThrow() {
        ShodroneUser user = getDummyShodroneUser("email@example.com");

        assertThrows(IllegalArgumentException.class, () -> new Representative(user, null));
    }

    @Test
    void sameAsShouldReturnTrueForSameObject() {
        ShodroneUser user = getDummyShodroneUser("email@example.com");
        RepresentativePosition position = RepresentativePosition.valueOf("Manager");
        Representative rep = new Representative(user, position);

        assertTrue(rep.sameAs(rep));
    }

    @Test
    void sameAsShouldReturnFalseForDifferentType() {
        ShodroneUser user = getDummyShodroneUser("email@example.com");
        RepresentativePosition position = RepresentativePosition.valueOf("Manager");
        Representative rep = new Representative(user, position);

        assertFalse(rep.sameAs(new Object()));
    }

    @Test
    void sameAsShouldReturnFalseForDifferentRepresentative() {
        ShodroneUser user1 = getDummyShodroneUser("user1@example.com", PhoneNumber.valueOf("+1000000001"));
        ShodroneUser user2 = getDummyShodroneUser("user2@example.com", PhoneNumber.valueOf("+1000000002"));
        RepresentativePosition pos = RepresentativePosition.valueOf("Manager");

        Representative rep1 = new Representative(user1, pos);
        Representative rep2 = new Representative(user2, pos);

        assertFalse(rep1.sameAs(rep2));
    }

    @Test
    void identityReturnsNullBeforePersistence() {
        ShodroneUser user = getDummyShodroneUser("email@example.com");
        RepresentativePosition pos = RepresentativePosition.valueOf("Manager");
        Representative rep = new Representative(user, pos);

        assertNull(rep.identity());
    }

    @Test
    void hasEmailShouldReturnTrueForCorrectEmail() {
        ShodroneUser user = getDummyShodroneUser("email@example.com");
        RepresentativePosition position = RepresentativePosition.valueOf("Manager");
        Representative representative = new Representative(user, position);

        assertTrue(representative.hasEmail("email@example.com"));
    }

    @Test
    void hasEmailShouldReturnFalseForIncorrectEmail() {
        ShodroneUser user = getDummyShodroneUser("email@example.com");
        RepresentativePosition position = RepresentativePosition.valueOf("Manager");
        Representative representative = new Representative(user, position);

        assertFalse(representative.hasEmail("incorrectEmail@example.com"));
    }
}