package shodrone.figureManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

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
