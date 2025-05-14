package shodrone.figureManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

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
