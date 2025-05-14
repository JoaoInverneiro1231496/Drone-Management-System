package shodrone.figureManagement.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.Address;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.customerManagement.domain.CustomerName;
import shodrone.customerManagement.domain.VATNumber;
import shodrone.userManagement.domain.ShodroneRoles;
import shodrone.userManagement.domain.ShodroneUser;
import shodrone.userManagement.domain.ShodroneUserFactory;
import eapli.framework.infrastructure.authz.domain.model.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class FigureTest {

    private FigureName name;
    private FigureDescription description;
    private Set<FigureKeyword> keywords = new HashSet<>();

    private FigureExclusivityStatus exclusivityStatusPublic;
    private FigureExclusivityStatus exclusivityStatusPrivateLimit;
    private FigureExclusivityStatus exclusivityStatusPrivateLifetime;

    private Customer customer;
    private ShodroneUser showDesigner;

    @BeforeEach
    void setUp() {

        Calendar startDate = Calendar.getInstance();
        Calendar endDate = Calendar.getInstance();
        endDate.add(Calendar.MONTH, 1);

        name = FigureName.valueOf("Figure Name");
        description = FigureDescription.valueOf("Figure Description");
        exclusivityStatusPublic = new FigureExclusivityStatus(null, null);
        exclusivityStatusPrivateLimit = new FigureExclusivityStatus(startDate, null);
        exclusivityStatusPrivateLifetime = new FigureExclusivityStatus(startDate, endDate);

        keywords.add(FigureKeyword.valueOf("KeyTest"));
        keywords.add(FigureKeyword.valueOf("WordTest"));

        customer = getExampleCostumer();
        showDesigner = getExampleShowDesigner("showdesignerexample@shodrone.com", "+351987654321");
    }


    private static ShodroneUser getExampleShowDesigner(final String email, final String phoneNumber) {
        final SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        final SystemUser systemUser = userBuilder.withEmailAsUsername(email).withName("FirstName", "LastName")
                .withPassword("Pass123").withRoles(ShodroneRoles.SHOW_DESIGNER).build();

        return ShodroneUserFactory.makeUser(systemUser, phoneNumber);
    }

    private Customer getExampleCostumer() {
        return new Customer(CustomerName.valueOf("Test"),
                Address.valueOf("Address"), VATNumber.valueOf("PT987654321"),
                CustomerMembership.REGULAR);
    }


    @Test
    void figureShouldBeCreatedSuccessfullyWithoutCustomer() {
        Figure figure = new Figure(name, description, exclusivityStatusPublic, keywords, null, showDesigner);

        assertEquals(name, figure.name());
        assertEquals(description, figure.description());
        assertEquals(exclusivityStatusPublic, figure.exclusivityStatus());
        assertEquals(keywords.size(), figure.keywords().size());
        assertEquals(FigureStatus.ACTIVE, figure.status());
        assertEquals(showDesigner, figure.showDesigner());
        assertNull(figure.customer());
    }

    @Test
    void figureShouldBeCreatedSuccessfullyWithCustomer() {
        Figure figure = new Figure(name, description, exclusivityStatusPublic, keywords, customer, showDesigner);

        assertEquals(name, figure.name());
        assertEquals(description, figure.description());
        assertEquals(exclusivityStatusPublic, figure.exclusivityStatus());
        assertEquals(keywords.size(), figure.keywords().size());
        assertEquals(FigureStatus.ACTIVE, figure.status());
        assertEquals(showDesigner, figure.showDesigner());
        assertEquals(customer, figure.customer());
    }

    @Test
    void figureShouldBeCreatedSuccessfullyWithCustomerAndPrivateLimitStatus() {
        Figure figure = new Figure(name, description, exclusivityStatusPrivateLimit, keywords, customer, showDesigner);

        assertEquals(name, figure.name());
        assertEquals(description, figure.description());
        assertEquals(exclusivityStatusPrivateLimit, figure.exclusivityStatus());
        assertEquals(keywords.size(), figure.keywords().size());
        assertEquals(FigureStatus.ACTIVE, figure.status());
        assertEquals(showDesigner, figure.showDesigner());
        assertEquals(customer, figure.customer());
    }

    @Test
    void figureShouldBeCreatedSuccessfullyWithCustomerAndPrivateLifetimeStatus() {
        Figure figure = new Figure(name, description, exclusivityStatusPrivateLifetime, keywords, customer, showDesigner);

        assertEquals(name, figure.name());
        assertEquals(description, figure.description());
        assertEquals(exclusivityStatusPrivateLifetime, figure.exclusivityStatus());
        assertEquals(keywords.size(), figure.keywords().size());
        assertEquals(FigureStatus.ACTIVE, figure.status());
        assertEquals(showDesigner, figure.showDesigner());
        assertEquals(customer, figure.customer());
    }

    @Test
    void constructorShouldThrowIfNameIsNull() {
        try {
            new Figure(null, description, exclusivityStatusPublic, keywords, customer, showDesigner);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    void constructorShouldThrowIfDescriptionIsNull() {
        try {
            new Figure(name, null, exclusivityStatusPublic, keywords, customer, showDesigner);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    void constructorShouldThrowIfExclusivityStatusIsNull() {
        try {
            new Figure(name, description, null, keywords, customer, showDesigner);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    void constructorShouldThrowIfKeywordsIsNull() {
        try {
            new Figure(name, description, exclusivityStatusPublic, null, customer, showDesigner);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    void constructorShouldThrowIfShowDesignerIsNull() {
        try {
            new Figure(name, description, exclusivityStatusPublic, keywords, customer, null);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    void decommissionShouldChangeStatus() {
        Figure figure = new Figure(name, description, exclusivityStatusPublic, keywords, customer, showDesigner);
        figure.decommission();

        assertEquals(FigureStatus.DECOMMISSIONED, figure.status());
    }

    @Test
    void sameAsShouldReturnTrueForSameObject() {
        Figure figure1 = new Figure(name, description, exclusivityStatusPublic, keywords, customer, showDesigner);
        Figure figure2 = figure1;

        assertTrue(figure1.sameAs(figure2));
    }

    @Test
    void toStringShouldReturnTheNameOfTheFigure() {
        Figure figure1 = new Figure(name, description, exclusivityStatusPublic, keywords, customer, showDesigner);
        assertTrue(figure1.toString().equals(name.toString()));
    }

    /*ID Tests only work when the figure is saved on the repository

    Functions not tested

    - identity();
    - sameAs() (when two objects had the same values but not the same id);

    */

}
