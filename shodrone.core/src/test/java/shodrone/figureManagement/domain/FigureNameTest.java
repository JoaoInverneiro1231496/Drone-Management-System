package shodrone.figureManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertNotEquals;


/**
 * Unit tests for the FigureName class.
 *
 * This test file validates correct behavior of the FigureName value object
 * including creation, equality checks, and hash code validation.
 *
 * Test Index:
 *
 * 1. validNameShouldCreateInstance()
 *      Verifies that a valid name creates a proper instance.
 *
 * 2. emptyNameShouldThrowException()
 *      Validates that an empty name throws an IllegalArgumentException.
 *
 * 3. nullNameShouldThrowException()
 *      Validates that a null name throws an IllegalArgumentException.
 *
 * 4. equalNamesShouldBeEqual()
 *      Ensures two instances with the same value are equal.
 *
 * 5. equalsShouldReturnTrueForSameReference()
 *      Validates equals method for same object reference.
 *
 * 6. differentNamesShouldNotBeEqual()
 *      Ensures names with different values are not equal.
 *
 * 7. notEqualToOtherObjectType()
 *      Verifies inequality with an object of different type.
 *
 * 8. differentNamesShouldProbablyHaveDifferentHashCodes()
 *      Confirms that different values likely produce different hash codes.
 *
 * Note:
 * - Not 100% coverage due to the protected no-args constructor for JPA only.
 */


public class FigureNameTest {


    @Test
    void validNameShouldCreateInstance() {
        FigureName name = FigureName.valueOf("Figure Name");
        assertEquals("Figure Name", name.toString());
    }

    @Test
    void emptyNameShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> FigureName.valueOf(""));
    }

    @Test
    void nullNameShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> FigureName.valueOf(null));
    }

    @Test
    void equalNamesShouldBeEqual() {
        FigureName name1 = FigureName.valueOf("Figure Name");
        FigureName name2 = FigureName.valueOf("Figure Name");
        assertEquals(name1, name2);
        assertEquals(name1.hashCode(), name2.hashCode());
    }

    @Test
    void equalsShouldReturnTrueForSameReference() {
        FigureName name = FigureName.valueOf("Figure Name");
        assertEquals(name, name);
    }

    @Test
    void differentNamesShouldNotBeEqual() {
        FigureName name1 = FigureName.valueOf("Figure Name");
        FigureName name2 = FigureName.valueOf("Figure Name 2");
        assertNotEquals(name1, name2);
    }

    @Test
    void notEqualToOtherObjectType() {
        FigureName name = FigureName.valueOf("Figure Name");
        assertNotEquals(name, new Object());
    }

    @Test
    void differentNamesShouldProbablyHaveDifferentHashCodes() {
        FigureName name1 = FigureName.valueOf("Figure Name");
        FigureName name2 = FigureName.valueOf("Another Name");

        assertNotEquals(name1.hashCode(), name2.hashCode());
    }


    /* Not 100% coverage since it's not possible to test the protected no-args
    constructor for JPA use only.
     */
}
