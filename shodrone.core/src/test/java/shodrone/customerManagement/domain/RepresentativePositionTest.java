package shodrone.customerManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RepresentativePositionTest {

    @Test
    void validPositionShouldCreateInstance() {
        RepresentativePosition position = RepresentativePosition.valueOf("Manager");
        assertEquals("Manager", position.toString());
    }

    @Test
    void positionWithUnicodeLettersShouldBeAccepted() {
        RepresentativePosition position = RepresentativePosition.valueOf("Coördinator");
        assertEquals("Coördinator", position.toString());
    }

    @Test
    void positionWithPunctuationShouldBeAccepted() {
        RepresentativePosition position = RepresentativePosition.valueOf("Vice-President, Operations");
        assertEquals("Vice-President, Operations", position.toString());
    }

    @Test
    void emptyPositionShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> RepresentativePosition.valueOf(""));
    }

    @Test
    void nullPositionShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> RepresentativePosition.valueOf(null));
    }

    @Test
    void invalidCharactersShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> RepresentativePosition.valueOf("Manager@123"));
    }

    @Test
    void equalPositionsShouldBeEqual() {
        RepresentativePosition p1 = RepresentativePosition.valueOf("Manager");
        RepresentativePosition p2 = RepresentativePosition.valueOf("Manager");
        assertEquals(p1, p2);
        assertEquals(p1.hashCode(), p2.hashCode());
    }


    @Test
    void equalsShouldReturnTrueForSameReference() {
        RepresentativePosition p = RepresentativePosition.valueOf("Manager");
        assertEquals(p, p);
    }

    @Test
    void differentPositionsShouldNotBeEqual() {
        RepresentativePosition p1 = RepresentativePosition.valueOf("Manager");
        RepresentativePosition p2 = RepresentativePosition.valueOf("Assistant");
        assertNotEquals(p1, p2);
    }

    @Test
    void notEqualToOtherObjectType() {
        RepresentativePosition position = RepresentativePosition.valueOf("Manager");
        assertNotEquals(position, new Object());
    }
}