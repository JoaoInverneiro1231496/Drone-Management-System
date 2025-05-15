package shodrone.figureManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * Unit tests for the FigureDescription class.
 *
 * This test file validates the correct behavior of the FigureDescription
 * value object including its creation, equality logic, and error handling.
 *
 * Test Index:
 *
 * 1. validDescriptionShouldCreateInstance()
 *      Verifies that a valid description creates a proper instance.
 *
 * 2. emptyNameShouldThrowException()
 *      Validates that an empty description throws an IllegalArgumentException.
 *
 * 3. nullNameShouldThrowException()
 *      Validates that a null description throws an IllegalArgumentException.
 *
 * 4. equalDescriptionsShouldBeEqual()
 *      Ensures two instances with the same value are equal.
 *
 * 5. equalsShouldReturnTrueForSameReference()
 *      Validates equals method for same object reference.
 *
 * 6. differentNamesShouldNotBeEqual()
 *      Ensures different descriptions are not equal.
 *
 * 7. notEqualToOtherObjectType()
 *      Verifies inequality with an object of different type.
 *
 * 8. differentDescriptionsShouldProbablyHaveDifferentHashCodes()
 *      Optional check to verify that different values have different hash codes.
 *
 * Note:
 * - Not 100% coverage due to the protected no-args constructor for JPA only.
 */

public class FigureDescriptionTest {


    @Test
    void validDescriptionShouldCreateInstance() {
        FigureDescription description = FigureDescription.valueOf("Figure Description");
        assertEquals("Figure Description", description.toString());
    }

    @Test
    void emptyNameShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> FigureDescription.valueOf(""));
    }

    @Test
    void nullNameShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> FigureDescription.valueOf(null));
    }

    @Test
    void equalDescriptionsShouldBeEqual() {
        FigureName name1 = FigureName.valueOf("Figure Description");
        FigureName name2 = FigureName.valueOf("Figure Description");
        assertEquals(name1, name2);
        assertEquals(name1.hashCode(), name2.hashCode());
    }

    @Test
    void equalsShouldReturnTrueForSameReference() {
        FigureDescription description = FigureDescription.valueOf("Figure Description");
        assertEquals(description, description);
    }

    @Test
    void differentNamesShouldNotBeEqual() {
        FigureDescription description1 = FigureDescription.valueOf("Figure Description 1");
        FigureDescription description2 = FigureDescription.valueOf("Figure Description 2");
        assertNotEquals(description1, description2);
    }

    @Test
    void notEqualToOtherObjectType() {
        FigureDescription description = FigureDescription.valueOf("Figure Description");
        assertNotEquals(description, new Object());
    }

    @Test
    void differentDescriptionsShouldProbablyHaveDifferentHashCodes() {
        FigureDescription description1 = FigureDescription.valueOf("Figure Description 1");
        FigureDescription description2 = FigureDescription.valueOf("Figure Description 2");

        assertNotEquals(description1.hashCode(), description2.hashCode()); // Opcional
    }


    /* Not 100% coverage since it's not possible to test the protected no-args
    constructor for JPA use only.
     */

}
