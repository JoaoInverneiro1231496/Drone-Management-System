package shodrone.categoryManagement;

import eapli.framework.time.util.CurrentTimeCalendars;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.categoryManagement.domain.Category;
import shodrone.categoryManagement.domain.CategoryDescription;
import shodrone.categoryManagement.domain.CategoryName;
import shodrone.categoryManagement.domain.CategoryStatus;

import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.*;

class CategoryTest {
    private CategoryName name;
    private CategoryName badName;
    private CategoryDescription description;
    private Calendar creationDate;
    private Calendar alterationDate;

    @BeforeEach
    void setUp() {
        name = CategoryName.valueOf("Category Name");
        badName = CategoryName.valueOf("Bad_Name!");
        description = CategoryDescription.valueOf("Category Description");
        creationDate = CurrentTimeCalendars.now();
        alterationDate = CurrentTimeCalendars.now();
    }

    @Test
    void categoryShouldBeCreatedWithBasicConstructor() {
        Category category = new Category(name, description, creationDate);

        assertEquals(name, category.name());
        assertEquals(description, category.description());
        assertEquals(creationDate, category.creationDate());
        assertEquals(CategoryStatus.ACTIVE, category.status()); // Check if the customer has the "created" status by default
        assertNull(category.alterationDate());
    }

    @Test
    void constructorShouldThrowOnIncorrectFormat() {
        assertThrows(IllegalArgumentException.class, () -> new Category(badName, description, creationDate));
    }

    @Test
    void constructorShouldThrowOnNullParameters() {
        assertThrows(IllegalArgumentException.class, () -> new Category(null, description, creationDate));
        assertThrows(IllegalArgumentException.class, () -> new Category(name, null, creationDate));
        assertThrows(IllegalArgumentException.class, () -> new Category(name, description, null));
    }

    @Test
    void editNameShouldSucceed() {
        Category category = new Category(name, description, creationDate);
        category.editName(CategoryName.valueOf("New Name"));

        assertEquals("New Name", category.name().toString());
    }

    @Test
    void editNameShouldThrowOnIncorrectFormat() {
        Category category = new Category(name, description, creationDate);
        assertThrows(IllegalArgumentException.class, () -> category.editName(badName));
    }

    @Test
    void editNameShouldThrowOnNull() {
        Category category = new Category(name, description, creationDate);
        assertThrows(IllegalArgumentException.class, () -> category.editName(null));
    }

    @Test
    void editDescriptionShouldSucceed() {
        Category category = new Category(name, description, creationDate);
        category.editDescription(CategoryDescription.valueOf("New Description"));

        assertEquals("New Description", category.description().toString());
    }

    @Test
    void editDescriptionShouldThrowOnNull() {
        Category category = new Category(name, description, creationDate);
        assertThrows(IllegalArgumentException.class, () -> category.editDescription(null));
    }

    @Test
    void toggleStatusShouldSucceed() {
        Category category = new Category(name, description, creationDate);
        category.toggleStatus(alterationDate);
        assertEquals(CategoryStatus.INACTIVE, category.status());
        category.toggleStatus(alterationDate);
        assertEquals(CategoryStatus.ACTIVE, category.status());
    }

    @Test
    void toggleStatusShouldThrowOnNull() {
        Category category = new Category(name, description, creationDate);
        assertThrows(IllegalArgumentException.class, () -> category.toggleStatus(null));
    }

    @Test
    void toStringShouldReturnName() {
        Category category = new Category(name, description, creationDate);
        assertEquals(name.toString(), category.toString());
    }

    @Test
    void sameAsShouldReturnTrueForSameIdentity() {
        Category category1 = new Category(name, description, creationDate);
        Category category2 = new Category(name, description, creationDate);
        assertTrue(category1.sameAs(category2));
    }

    @Test
    void sameAsShouldReturnFalseForDifferentIdentity() {
        CategoryName anotherName = CategoryName.valueOf("Another Name");
        Category category1 = new Category(name, description, creationDate);
        Category category2 = new Category(anotherName, description, creationDate);
        assertFalse(category1.sameAs(category2));
    }

    @Test
    void sameAsShouldReturnFalseForDifferentObject() {
        Category category1 = new Category(name, description, creationDate);
        assertFalse(category1.sameAs(new Object()));
    }

    @Test
    void sameAsShouldReturnFalseForNull() {
        Category category1 = new Category(name, description, creationDate);
        assertFalse(category1.sameAs(null));
    }
}
