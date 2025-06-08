package shodrone.figureManagement.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.PluginFileName;
import shodrone.dslManagement.domain.DSLPlugin;
import shodrone.dslManagement.domain.DSLVersion;
import shodrone.dslManagement.domain.Version;
import shodrone.categoryManagement.domain.Category;
import shodrone.categoryManagement.domain.CategoryDescription;
import shodrone.categoryManagement.domain.CategoryName;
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


/**
 * Unit tests for the FigureBuilder class.
 *
 * This test file verifies the behavior of the FigureBuilder, including the successful
 * creation of Figure instances using the builder.
 *
 * Test Index:
 *
 * 1. figureShouldBeBuiltSuccessfully()
 *      Verifies that a valid Figure is successfully created using the builder with all
 *      required fields provided.
 *
 * 2. builderShouldThrowIfNameIsNull()
 *      Ensures the builder throws an exception when the name is null.
 *
 * 3. builderShouldThrowIfDescriptionIsNull()
 *      Ensures the builder throws an exception when the description is null.
 *
 * 4. builderShouldThrowIfExclusivityStatusIsNull()
 *      Ensures the builder throws an exception when the exclusivity status is null.
 *
 * 5. builderShouldThrowIfKeywordsAreNull()
 *      Ensures the builder throws an exception when the keywords set is null.
 *
 * 6. builderShouldThrowIfShowDesignerIsNull()
 *      Ensures the builder throws an exception when the show designer is null.
 */



public class FigureBuilderTest {
    private String name;
    private String description;
    private Set<String> keywords = new HashSet<>();
    private Set<Category> categories = new HashSet<>();
    private String publicStatus;
    private String privateStatus;
    private String endDate;
    private Customer customer;
    private ShodroneUser showDesigner;

    private String figureDSL;
    private DSLVersion dslVersion;

    @BeforeEach
    void setUp() {
        name = "Figure Name";
        description = "Figure Description";
        keywords.add("KeyTest");
        keywords.add("WordTest");
        categories.add(new Category(CategoryName.valueOf("CategoryTest"), CategoryDescription.valueOf("Category Description"), Calendar.getInstance()));
        publicStatus = "Public";
        privateStatus = "Private";
        endDate = "01/01/2800";

        customer = getExampleCostumer();
        showDesigner = getExampleShowDesigner("showdesignerexample@shodrone.com", "+351987654321");

        /* Sprint 3 - DSL */

        figureDSL = "dslfile.txt";
        Version version = Version.valueOf("1.1.1");
        dslVersion = new DSLVersion(version, new DSLPlugin(PluginFileName.valueOf("plugin.g4")));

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
    void buildWithAllFieldsPublic() {
        FigureBuilder builder = new FigureBuilder()
                .withName(name)
                .withDescription(description)
                .withKeywords(keywords)
                .withExclusivityStatus(publicStatus, null)
                .withCustomer(customer)
                .withShodroneUser(showDesigner)
                .withDSL(figureDSL)
                .withDSLVersion(dslVersion);

        Figure figure = builder.build();

        assertNotNull(figure);
        assertEquals(FigureName.valueOf(name), figure.name());
        assertEquals(FigureDescription.valueOf(description), figure.description());
        assertEquals(2, figure.keywords().size());
        assertTrue(figure.exclusivityStatus().isPublic());
        assertNull(figure.exclusivityStatus().startDate());
        assertNull(figure.exclusivityStatus().endDate());
        assertEquals(customer, figure.customer());
        assertEquals(showDesigner, figure.showDesigner());

        assertEquals(FigureDSL.valueOf(figureDSL), figure.dsl());
        assertEquals(dslVersion, figure.dslVersion());

    }

    @Test
    void buildWithAllFieldsPrivateNoEndDate() {
        FigureBuilder builder = new FigureBuilder()
                .withName(name)
                .withDescription(description)
                .withKeywords(keywords)
                .withExclusivityStatus(privateStatus, null)
                .withCustomer(customer)
                .withShodroneUser(showDesigner)
                .withDSL(figureDSL)
                .withDSLVersion(dslVersion);

        Figure figure = builder.build();

        assertNotNull(figure);
        assertEquals(FigureName.valueOf(name), figure.name());
        assertEquals(FigureDescription.valueOf(description), figure.description());
        assertEquals(2, figure.keywords().size());
        assertFalse(figure.exclusivityStatus().isPublic());
        assertNotNull(figure.exclusivityStatus().startDate());
        assertNull(figure.exclusivityStatus().endDate());
        assertEquals(customer, figure.customer());
        assertEquals(showDesigner, figure.showDesigner());
    }

    @Test
    void buildWithAllFieldsPrivateWithEndDate() {
        FigureBuilder builder = new FigureBuilder()
                .withName(name)
                .withDescription(description)
                .withKeywords(keywords)
                .withExclusivityStatus(privateStatus, endDate)
                .withCustomer(customer)
                .withShodroneUser(showDesigner)
                .withDSL(figureDSL)
                .withDSLVersion(dslVersion);

        Figure figure = builder.build();

        assertNotNull(figure);
        assertEquals(FigureName.valueOf(name), figure.name());
        assertEquals(FigureDescription.valueOf(description), figure.description());
        assertEquals(2, figure.keywords().size());
        assertFalse(figure.exclusivityStatus().isPublic());
        assertNotNull(figure.exclusivityStatus().startDate());
        assertNotNull(figure.exclusivityStatus().endDate());
        assertEquals(customer, figure.customer());
        assertEquals(showDesigner, figure.showDesigner());
    }

    @Test
    void buildWithNoCustomer() {
        FigureBuilder builder = new FigureBuilder()
                .withName(name)
                .withDescription(description)
                .withKeywords(keywords)
                .withExclusivityStatus(publicStatus, null)
                .withCustomer(null)
                .withShodroneUser(showDesigner)
                .withDSL(figureDSL)
                .withDSLVersion(dslVersion);

        Figure figure = builder.build();

        assertNotNull(figure);
        assertEquals(FigureName.valueOf(name), figure.name());
        assertEquals(FigureDescription.valueOf(description), figure.description());
        assertEquals(2, figure.keywords().size());
        assertTrue(figure.exclusivityStatus().isPublic());
        assertNull(figure.exclusivityStatus().startDate());
        assertNull(figure.exclusivityStatus().endDate());
        assertNull(figure.customer());
        assertEquals(showDesigner, figure.showDesigner());
    }


    @Test
    void withNullNameShouldThrow() {
        FigureBuilder builder = new FigureBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withName(null));
    }

    @Test
    void withNullDescriptionShouldThrow() {
        FigureBuilder builder = new FigureBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withDescription(null));
    }

    @Test
    void withNullKeywordsShouldThrow() {
        FigureBuilder builder = new FigureBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withKeywords(null));
    }

    @Test
    void withNullShowDesignerShouldThrow() {
        FigureBuilder builder = new FigureBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withShodroneUser(null));
    }

    /* Not 100% coverage since it's not possible to test the protected no-args
    constructor for JPA use only.
     */

}
