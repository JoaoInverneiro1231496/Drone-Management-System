package shodrone.categoryManagement;

import org.junit.jupiter.api.Test;
import shodrone.categoryManagement.domain.CategoryDescription;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class CategoryDescriptionTest {
    @Test
    void validDescriptionShouldCreateInstance() {
        CategoryDescription description = CategoryDescription.valueOf("Category Description");
        assertEquals("Category Description", description.toString());
    }

    @Test
    void equalDescriptionsShouldBeEqual() {
        CategoryDescription description1 = CategoryDescription.valueOf("Category Description");
        CategoryDescription description2 = CategoryDescription.valueOf("Category Description");
        assertEquals(description1, description2);
        assertEquals(description1.hashCode(), description2.hashCode());
    }

    @Test
    void equalsShouldReturnTrueForSameReference() {
        CategoryDescription description = CategoryDescription.valueOf("Category Description");
        assertEquals(description, description);
    }

    @Test
    void differentDescriptionsShouldNotBeEqual() {
        CategoryDescription description1 = CategoryDescription.valueOf("Category Description1");
        CategoryDescription description2 = CategoryDescription.valueOf("Category Description2");
        assertNotEquals(description1, description2);
    }

    @Test
    void notEqualToOtherObjectType() {
        CategoryDescription description = CategoryDescription.valueOf("Category Description");
        assertNotEquals(description, new Object());
    }
}
