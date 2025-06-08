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
 * Unit tests for the FigureCategory class.
 *
 * This test file validates the correct behavior of the FigureCategory constructor
 * and equality logic.
 *
 * Test Index:
 *
 * 1. figureCategoryShouldBeCreatedSuccessfully()
 *      Verifies creation of a valid FigureCategory with a figure and a category.
 *
 * 2. figureCategoryEqualsShouldReturnTrueForSameFigureAndCategory()
 *      Ensures that equals() returns true when comparing FigureCategory objects
 *      with the same figure and category.
 *
 * 3. figureCategoryEqualsShouldReturnFalseForDifferentFiguresOrCategories()
 *      Ensures that equals() returns false when comparing FigureCategory objects
 *      with different figures or different categories.
 *
 * 4. figureCategoryConstructorShouldThrowIfFigureIsNull()
 *      Validates that the constructor throws an exception when the figure is null.
 *
 * 5. figureCategoryConstructorShouldThrowIfCategoryIsNull()
 *      Validates that the constructor throws an exception when the category is null.
 */

public class FigureCategoryTest {

    private Category category1;
    private Figure figure;

    private FigureName name;
    private FigureDescription description;
    private Set<FigureKeyword> keywords = new HashSet<>();
    private FigureExclusivityStatus exclusivityStatus;
    private Customer customer;
    private ShodroneUser showDesigner;

    private FigureDSL figureDSL;
    private DSLVersion dslVersion;

    @BeforeEach
    void setUp() {
        Calendar now = Calendar.getInstance();
        Calendar oneMonthLater = Calendar.getInstance();
        oneMonthLater.add(Calendar.MONTH, 1);

        name = FigureName.valueOf("Figure Name");
        description = FigureDescription.valueOf("Figure Description");
        exclusivityStatus = new FigureExclusivityStatus(null, null);

        keywords.add(FigureKeyword.valueOf("KeyTest"));
        keywords.add(FigureKeyword.valueOf("WordTest"));

        customer = getExampleCustomer();
        showDesigner = getExampleShowDesigner("showdesigner@example.com", "+351987654321");

        /* Sprint 3 - DSL */

        Version version = Version.valueOf("1.1.1");
        dslVersion = new DSLVersion(version, new DSLPlugin(PluginFileName.valueOf("plugin.g4")));
        figureDSL = new FigureDSL("dslfile.txt");

        figure = new Figure(name, description, exclusivityStatus, keywords, customer, showDesigner, figureDSL, dslVersion);

        category1 = new Category(CategoryName.valueOf("Category One"), CategoryDescription.valueOf("Description One"), now);
    }

    private static ShodroneUser getExampleShowDesigner(final String email, final String phoneNumber) {
        final SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        final SystemUser systemUser = userBuilder.withEmailAsUsername(email).withName("FirstName", "LastName")
                .withPassword("Pass123").withRoles(ShodroneRoles.SHOW_DESIGNER).build();

        return ShodroneUserFactory.makeUser(systemUser, phoneNumber);
    }

    private Customer getExampleCustomer() {
        return new Customer(CustomerName.valueOf("Test"),
                Address.valueOf("Address"), VATNumber.valueOf("PT987654321"),
                CustomerMembership.REGULAR);
    }

    @Test
    void figureCategoryShouldBeCreatedSuccessfully() {
        FigureCategory figureCategory = new FigureCategory(figure, category1);

        assertEquals(figure, figureCategory.figure());
        assertEquals(category1, figureCategory.category());
    }

    @Test
    void figureCategoryEqualsShouldReturnTrueForSameFigureAndCategory() {
        FigureCategory figureCategory1 = new FigureCategory(figure, category1);
        FigureCategory figureCategory2 = figureCategory1;

        assertEquals(figureCategory1, figureCategory2);
        assertEquals(figureCategory1.hashCode(), figureCategory2.hashCode());
    }

    @Test
    void figureCategoryEqualsShouldReturnFalseForDifferentFiguresOrCategories() {
        FigureCategory figureCategory1 = new FigureCategory(figure, category1);
        FigureCategory figureCategory2 = new FigureCategory(figure, category1);

        assertNotEquals(figureCategory1, figureCategory2);
    }

    @Test
    void figureCategoryConstructorShouldThrowIfFigureIsNull() {
        try {
            new FigureCategory(null, category1);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    void figureCategoryConstructorShouldThrowIfCategoryIsNull() {
        try {
            new FigureCategory(figure, null);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }
}
