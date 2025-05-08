package shodrone.userManagement.application;

import eapli.framework.infrastructure.authz.domain.model.*;
import org.junit.jupiter.api.Test;
import shodrone.userManagement.domain.ShodroneRoles;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FilterUsersServiceTest {

    private static SystemUser getDummyUser(final String email, final Role... roles) {
        final SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        return userBuilder.withEmailAsUsername(email).withName("FirstName", "LastName")
                .withPassword("Password1").withRoles(roles).build();
    }

    @Test
    void filterBackofficeUsersShouldReturnOnlyUsersWithoutCustomerRole() {
        SystemUser user1 = getDummyUser("admin@example.com", ShodroneRoles.ADMIN);
        SystemUser user2 = getDummyUser("customer@example.com", ShodroneRoles.CUSTOMER);
        SystemUser user3 = getDummyUser("collaborator@example.com", ShodroneRoles.CRM_COLLABORATOR);
        SystemUser user4 = getDummyUser("customerCollaborator@example.com", ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CUSTOMER);

        List<SystemUser> input = List.of(user1, user2, user3, user4);
        List<SystemUser> result = FilterUsersService.filterBackofficeUsers(input);

        assertEquals(2, result.size());
        assertTrue(result.contains(user1));
        assertTrue(result.contains(user3));
        assertFalse(result.contains(user2));
        assertFalse(result.contains(user4));
    }

    @Test
    void filterBackofficeUsersShouldReturnEmptyListWhenAllAreCustomers() {
        SystemUser customer1 = getDummyUser("customer1@example.com", ShodroneRoles.CUSTOMER);
        SystemUser customer2 = getDummyUser("customer2@example.com", ShodroneRoles.CUSTOMER);

        List<SystemUser> input = List.of(customer1, customer2);
        List<SystemUser> result = FilterUsersService.filterBackofficeUsers(input);

        assertTrue(result.isEmpty());
    }

    @Test
    void filterBackofficeUsersShouldReturnEmptyListWhenInputIsEmpty() {
        List<SystemUser> result = FilterUsersService.filterBackofficeUsers(new ArrayList<>());

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void filterBackofficeUsersShouldReturnAllWhenNoOneHasCustomerRole() {
        SystemUser user1 = getDummyUser("user1@example.com", ShodroneRoles.ADMIN);
        SystemUser user2 = getDummyUser("user2@example.com", ShodroneRoles.DRONE_TECH);

        List<SystemUser> input = List.of(user1, user2);
        List<SystemUser> result = FilterUsersService.filterBackofficeUsers(input);

        assertEquals(2, result.size());
        assertTrue(result.containsAll(input));
    }
}