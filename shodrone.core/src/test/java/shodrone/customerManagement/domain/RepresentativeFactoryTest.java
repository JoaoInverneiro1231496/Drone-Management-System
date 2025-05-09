package shodrone.customerManagement.domain;

import eapli.framework.infrastructure.authz.domain.model.NilPasswordPolicy;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.PhoneNumber;
import shodrone.userManagement.domain.ShodroneRoles;
import shodrone.userManagement.domain.ShodroneUser;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class RepresentativeFactoryTest {

    private static ShodroneUser getDummyShodroneUser() {
        final SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        final SystemUser systemUser = userBuilder.withEmailAsUsername("email@example.com").withName("FirstName", "LastName")
                .withPassword("Password1").withRoles(ShodroneRoles.ADMIN).build();

        return new ShodroneUser(systemUser, PhoneNumber.valueOf("+351912345678"));
    }

    @Test
    void createValidDataShouldCreateRepresentative() {
        ShodroneUser user = getDummyShodroneUser();
        Representative rep = RepresentativeFactory.makeRepresentative(user, "Manager");

        assertNotNull(rep);
        assertEquals(user, rep.shodroneUser());
        assertEquals("Manager", rep.position().toString());
    }
}