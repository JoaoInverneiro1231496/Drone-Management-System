package shodrone.categoryManagement;

import org.junit.jupiter.api.Test;
import shodrone.categoryManagement.domain.CategoryName;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class CategoryNameTest {
    @Test
    void validNameShouldCreateInstance() {
        CategoryName name = CategoryName.valueOf("Category Name");
        assertEquals("Category Name", name.toString());
    }

    @Test
    void emptyNameShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryName.valueOf(""));
    }

    @Test
    void nullNameShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryName.valueOf(null));
    }

    @Test
    void equalNamesShouldBeEqual() {
        CategoryName name1 = CategoryName.valueOf("Category Name");
        CategoryName name2 = CategoryName.valueOf("Category Name");
        assertEquals(name1, name2);
        assertEquals(name1.hashCode(), name2.hashCode());
    }

    @Test
    void equalsShouldReturnTrueForSameReference() {
        CategoryName name = CategoryName.valueOf("Category Name");
        assertEquals(name, name);
    }

    @Test
    void differentNamesShouldNotBeEqual() {
        CategoryName name1 = CategoryName.valueOf("Category Name1");
        CategoryName name2 = CategoryName.valueOf("Category Name2");
        assertNotEquals(name1, name2);
    }

    @Test
    void notEqualToOtherObjectType() {
        CategoryName name = CategoryName.valueOf("Category Name");
        assertNotEquals(name, new Object());
    }
}
