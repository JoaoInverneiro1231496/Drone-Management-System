package shodrone.userManagement.domain;

import eapli.framework.infrastructure.authz.domain.model.NilPasswordPolicy;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.PhoneNumber;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ShodroneUserFactoryTest {

    private static SystemUser getDummyUser() {
        final SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        return userBuilder.withEmailAsUsername("email@example.com").withName("FirstName", "LastName")
                .withPassword("Password1").withRoles(ShodroneRoles.ADMIN).build();
    }

    @Test
    void createValidDataShouldCreateShodroneUser() {
        SystemUser systemUser = getDummyUser();
        String validPhone = "+351912345678";

        ShodroneUser shodroneUser = ShodroneUserFactory.makeUser(systemUser, validPhone);

        assertNotNull(shodroneUser);
        assertEquals(shodroneUser.phoneNumber(), PhoneNumber.valueOf("+351912345678"));
    }
}