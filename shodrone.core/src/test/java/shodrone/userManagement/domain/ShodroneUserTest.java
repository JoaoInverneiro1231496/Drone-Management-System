package shodrone.userManagement.domain;

import eapli.framework.infrastructure.authz.domain.model.NilPasswordPolicy;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.PhoneNumber;

import static org.junit.jupiter.api.Assertions.*;

public class ShodroneUserTest {

    private static SystemUser getDummyUser(final String email) {
        final SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        return userBuilder.withEmailAsUsername(email).withName("FirstName", "LastName")
                .withPassword("Password1").withRoles(ShodroneRoles.ADMIN).build();
    }

    private static PhoneNumber getDummyPhoneNumber() {
        return PhoneNumber.valueOf("+351912345678");
    }

    @Test
    void createValidShodroneUser() {
        SystemUser user = getDummyUser("email@example.com");
        PhoneNumber phoneNumber = getDummyPhoneNumber();

        ShodroneUser shodroneUser = new ShodroneUser(user, phoneNumber);

        assertNotNull(shodroneUser);

        assertEquals(user, shodroneUser.systemUser());
        assertEquals(phoneNumber, shodroneUser.phoneNumber());
    }

    @Test
    void createValidShodroneUserWithDefaultStatus() {
        SystemUser user = getDummyUser("email@example.com");
        PhoneNumber phoneNumber = getDummyPhoneNumber();

        ShodroneUser shodroneUser = new ShodroneUser(user, phoneNumber);

        assertNotNull(shodroneUser);
        assertTrue(shodroneUser.systemUser().isActive()); // Check if the user has the "active" status by default
    }

    @Test
    void failToCreateWithNullSystemUser() {
        PhoneNumber phone = getDummyPhoneNumber();

        assertThrows(IllegalArgumentException.class, () -> new ShodroneUser(null, phone));
    }

    @Test
    void failToCreateWithNullPhoneNumber() {
        SystemUser user = getDummyUser("email@example.com");

        assertThrows(IllegalArgumentException.class, () -> new ShodroneUser(user, null));
    }

    @Test
    void sameAsReturnsTrueForSameReference() {
        SystemUser user = getDummyUser("email@example.com");
        PhoneNumber phone = getDummyPhoneNumber();

        ShodroneUser a = new ShodroneUser(user, phone);
        ShodroneUser b = a;

        assertTrue(a.sameAs(b));
    }

    @Test
    void sameAsReturnsFalseForDifferentObjects() {
        SystemUser user1 = getDummyUser("a@example.com");
        SystemUser user2 = getDummyUser("b@example.com");

        PhoneNumber phone1 = PhoneNumber.valueOf("+351912345670");
        PhoneNumber phone2 = PhoneNumber.valueOf("+351912345671");

        ShodroneUser a = new ShodroneUser(user1, phone1);
        ShodroneUser b = new ShodroneUser(user2, phone2);

        assertFalse(a.sameAs(b));
    }

    @Test
    void sameAsReturnsFalseWhenOtherIsNull() {
        SystemUser user = getDummyUser("email@example.com");
        PhoneNumber phone = getDummyPhoneNumber();
        ShodroneUser shodroneUser = new ShodroneUser(user, phone);

        assertFalse(shodroneUser.sameAs(null));
    }

    @Test
    void identityReturnsNullBeforePersistence() {
        SystemUser user = getDummyUser("email@example.com");
        PhoneNumber phone = getDummyPhoneNumber();

        ShodroneUser userEntity = new ShodroneUser(user, phone);

        assertNull(userEntity.identity());
    }

    @Test
    void emailReturnsValidEmail() {
        SystemUser user = getDummyUser("email@example.com");
        PhoneNumber phone = getDummyPhoneNumber();
        ShodroneUser shodroneUser = new ShodroneUser(user, phone);

        assertEquals("email@example.com", shodroneUser.email());
    }

}