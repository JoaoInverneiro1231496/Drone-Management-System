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
 * Unit tests for the Figure class.
 *
 * This test file validates the correct behavior of the Figure constructor,
 * Figure attributes, and Figure Class methods.
 *
 * Test Index:
 *
 * 1. figureShouldBeCreatedSuccessfullyWithoutCustomer()
 *      Verifies creation of a Figure without a customer assigned.
 *
 * 2. figureShouldBeCreatedSuccessfullyWithCustomer()
 *      Verifies creation of a Figure with a customer assigned.
 *
 * 3. figureShouldBeCreatedSuccessfullyWithCustomerAndPrivateLimitStatus()
 *      Verifies Figure creation with a customer and a private (lifetime)
 *      exclusivity status.
 *
 * 4. figureShouldBeCreatedSuccessfullyWithCustomerAndPrivateLifetimeStatus()
 *      Verifies Figure creation with a customer and a private exclusivity
 *      status with a time limit.
 *
 * 5. constructorShouldThrowIfNameIsNull()
 *      Validates that the constructor throws an exception when the
 *      name is null.
 *
 * 6. constructorShouldThrowIfDescriptionIsNull()
 *      Validates that the constructor throws an exception when the
 *      description is null.
 *
 * 7. constructorShouldThrowIfExclusivityStatusIsNull()
 *      Validates that the constructor throws an exception when the
 *      exclusivity status is null.
 *
 * 8. constructorShouldThrowIfKeywordSetIsEmpty()
 *      Validates that the constructor throws an exception when the keyword
 *      set is empty.
 *
 * 9. constructorShouldThrowIfCategorySetIsEmpty()
 *      Validates that the constructor throws an exception when the category
 *      set is empty.
 *
 * 10. constructorShouldThrowIfShowDesignerIsNull()
 *      Validates that the constructor throws an exception when the show
 *      designer is null.
 *
 * 11. decommissionShouldChangeStatus()
 *      Verifies that calling decommission() changes the figure's status
 *      to DECOMMISSIONED.
 *
 * 12. sameAsShouldReturnTrueForSameObject()
 *      Ensures the sameAs() method returns true when comparing a figure
 *      to itself.
 *
 * 13. toStringShouldReturnTheNameOfTheFigure()
 *      Validates that toString() returns the string representation of
 *      the figure’s name.
 *
 * 14. testAddingCategories()
 *      Ensures addCategories(categories) add all the requested categories
 *
 *
 * SPRINT 3 --------------------------------------------------
 *
 * 15. constructorShouldThrowIfDSLIsNull()
 *      Validates that the constructor throws an exception when the
 *      DSL is null.
 *
 * 16. constructorShouldThrowIfDSLVersionIsNull()
 *      Validates that the constructor throws an exception when the
 *      DSL Version is null.
 *
 *
 * Note:
 * - identity() is not tested because it requires repository persistence.
 * - sameAs() with two different instances holding the same values is not
 * tested due to ID-based comparison logic, ID is only added when saved on
 * the repository.
 */



public class FigureTest {

    private FigureName name;
    private FigureDescription description;
    private Set<FigureKeyword> keywords = new HashSet<>();
    private Set<Category> categories = new HashSet<>();

    private FigureExclusivityStatus exclusivityStatusPublic;
    private FigureExclusivityStatus exclusivityStatusPrivateLimit;
    private FigureExclusivityStatus exclusivityStatusPrivateLifetime;

    private Customer customer;
    private ShodroneUser showDesigner;

    private FigureDSL figureDSL;
    private DSLVersion dslVersion;

    @BeforeEach
    public void setUp() {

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

        categories.add(new Category(CategoryName.valueOf("CategoryTest"), CategoryDescription.valueOf("Category Description"), Calendar.getInstance()));
        categories.add(new Category(CategoryName.valueOf("CategoryTest2"), CategoryDescription.valueOf("Category Description"), Calendar.getInstance()));

        customer = getExampleCostumer();
        showDesigner = getExampleShowDesigner("showdesignerexample@shodrone.com", "+351987654321");

        /* Sprint 3 - DSL */

        Version version = Version.valueOf("1.1.1");
        dslVersion = new DSLVersion(version, new DSLPlugin(PluginFileName.valueOf("plugin.g4")));
        figureDSL = new FigureDSL("dslfile.txt");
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

    public Figure createFigure() {
        return new Figure(name, description, exclusivityStatusPrivateLifetime, keywords, customer, showDesigner, figureDSL, dslVersion);
    }


    @Test
    void figureShouldBeCreatedSuccessfullyWithoutCustomer() {
        Figure figure = new Figure(name, description, exclusivityStatusPublic, keywords, null, showDesigner, figureDSL, dslVersion);

        assertEquals(name, figure.name());
        assertEquals(description, figure.description());
        assertEquals(exclusivityStatusPublic, figure.exclusivityStatus());
        assertEquals(keywords.size(), figure.keywords().size());
        assertEquals(FigureStatus.ACTIVE, figure.status());
        assertEquals(showDesigner, figure.showDesigner());
        assertNull(figure.customer());

        assertEquals(figureDSL, figure.dsl());
        assertEquals(dslVersion, figure.dslVersion());
    }

    @Test
    void figureShouldBeCreatedSuccessfullyWithCustomer() {
        Figure figure = new Figure(name, description, exclusivityStatusPublic, keywords, customer, showDesigner, figureDSL, dslVersion);

        assertEquals(customer, figure.customer());
    }

    @Test
    void figureShouldBeCreatedSuccessfullyWithCustomerAndPrivateLimitStatus() {
        Figure figure = new Figure(name, description, exclusivityStatusPrivateLimit, keywords, customer, showDesigner, figureDSL, dslVersion);

        assertEquals(exclusivityStatusPrivateLimit, figure.exclusivityStatus());
        assertEquals(customer, figure.customer());
    }

    @Test
    void figureShouldBeCreatedSuccessfullyWithCustomerAndPrivateLifetimeStatus() {
        Figure figure = new Figure(name, description, exclusivityStatusPrivateLifetime, keywords, customer, showDesigner, figureDSL, dslVersion);

        assertEquals(exclusivityStatusPrivateLifetime, figure.exclusivityStatus());
        assertEquals(customer, figure.customer());
    }

    @Test
    void constructorShouldThrowIfNameIsNull() {
        try {
            new Figure(null, description, exclusivityStatusPublic, keywords, customer, showDesigner, figureDSL, dslVersion);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    void constructorShouldThrowIfDescriptionIsNull() {
        try {
            new Figure(name, null, exclusivityStatusPublic, keywords, customer, showDesigner, figureDSL, dslVersion);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    void constructorShouldThrowIfExclusivityStatusIsNull() {
        try {
            new Figure(name, description, null, keywords, customer, showDesigner, figureDSL, dslVersion);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    void constructorShouldThrowIfKeywordSetIsEmpty() {

        Set<FigureKeyword> emptySet = new HashSet<>();

        try {
            new Figure(name, description, exclusivityStatusPublic, emptySet , customer, showDesigner, figureDSL, dslVersion);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    void constructorShouldThrowIfCategorySetIsEmpty() {
        Set<Category> emptySet = new HashSet<>();

        try {
            new Figure(name, description, exclusivityStatusPublic, keywords , customer, showDesigner, figureDSL, dslVersion).addCategories(emptySet);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    void constructorShouldThrowIfShowDesignerIsNull() {
        try {
            new Figure(name, description, exclusivityStatusPublic, keywords, customer, null, figureDSL, dslVersion);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    void decommissionShouldChangeStatus() {
        Figure figure = new Figure(name, description, exclusivityStatusPublic, keywords, customer, showDesigner, figureDSL, dslVersion);
        figure.decommission();

        assertEquals(FigureStatus.DECOMMISSIONED, figure.status());
    }

    @Test
    void sameAsShouldReturnTrueForSameObject() {
        Figure figure1 = new Figure(name, description, exclusivityStatusPublic, keywords, customer, showDesigner, figureDSL, dslVersion);
        Figure figure2 = figure1;

        assertTrue(figure1.sameAs(figure2));
    }

    @Test
    void toStringShouldReturnTheNameOfTheFigure() {
        Figure figure = new Figure(name, description, exclusivityStatusPublic, keywords, customer, showDesigner, figureDSL, dslVersion);
        assertTrue(figure.toString().equals(name.toString()));
    }
    @Test
    void testAddingCategories(){
        Figure figure = new Figure(name, description, exclusivityStatusPublic, keywords, customer, showDesigner, figureDSL, dslVersion);
        figure.addCategories(categories);

        for (FigureCategory figureCategory: figure.categories()){
            assertTrue(categories.contains(figureCategory.category()));
        }

        assertEquals(2, figure.categories().size());

    }





    // SPRINT 3 -----------------------------

    @Test
    void constructorShouldThrowIfDSLIsNull() {
        try {
            new Figure(name, description, exclusivityStatusPublic, keywords, customer, showDesigner, null, dslVersion);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    void constructorShouldThrowIfDSLVersionIsNull() {
        try {
            new Figure(name, description, exclusivityStatusPublic, keywords, customer, showDesigner, figureDSL, null);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    // ----------------------------------------





    /*ID Tests only work when the figure is saved on the repository

    Functions not tested

    - identity();
    - sameAs() (when two objects had the same values but not the same id);

    */

}
