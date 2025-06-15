package shodrone.showProposalManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FigurePositionTest {

    @Test
    void valueOfShouldCreateInstanceWithValidPosition() {
        FigurePosition position = FigurePosition.valueOf(1);
        assertEquals(1, position.position());
    }

    @Test
    void valueOfShouldCreateInstanceWithZeroPosition() {
        FigurePosition position = FigurePosition.valueOf(0);
        assertEquals(0, position.position());
    }

    @Test
    void valueOfShouldThrowWithNegativePosition() {
        assertThrows(IllegalArgumentException.class, () -> FigurePosition.valueOf(-5));
    }

    @Test
    void toStringShouldReturnPositionAsString() {
        FigurePosition position = FigurePosition.valueOf(42);
        assertEquals("42", position.toString());
    }

    @Test
    void equalPositionsShouldBeEqual() {
        FigurePosition position1 = FigurePosition.valueOf(5);
        FigurePosition position2 = FigurePosition.valueOf(5);
        assertEquals(position1, position2);
    }

    @Test
    void equalsShouldReturnTrueForSameObject() {
        FigurePosition position = FigurePosition.valueOf(3);
        assertEquals(position, position);
    }

    @Test
    void differentPositionsShouldNotBeEqual() {
        FigurePosition position1 = FigurePosition.valueOf(1);
        FigurePosition position2 = FigurePosition.valueOf(2);
        assertNotEquals(position1, position2);
    }

    @Test
    void notEqualToOtherObjectType() {
        FigurePosition position = FigurePosition.valueOf(1);
        assertNotEquals(position, new Object());
    }

    @Test
    void equalPositionsShouldHaveSameHashCode() {
        FigurePosition position1 = FigurePosition.valueOf(7);
        FigurePosition position2 = FigurePosition.valueOf(7);
        assertEquals(position1.hashCode(), position2.hashCode());
    }
}