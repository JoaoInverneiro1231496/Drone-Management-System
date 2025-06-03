package shodrone.common.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShowDroneQtdTest {

    @Test
    void validQuantityShouldCreateInstance() {
        ShowDroneQtd droneQtd = ShowDroneQtd.valueOf(50);

        assertEquals(50, droneQtd.value());
    }

    @Test
    void zeroQuantityShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> ShowDroneQtd.valueOf(0));
    }

    @Test
    void negativeQuantityShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> ShowDroneQtd.valueOf(-1));
    }

    @Test
    void toStringShouldReturnFormattedQuantity() {
        ShowDroneQtd qtd = ShowDroneQtd.valueOf(3);
        assertEquals("3 units", qtd.toString());
    }

    @Test
    void equalQuantitiesShouldBeEqual() {
        ShowDroneQtd droneQtd = ShowDroneQtd.valueOf(50);
        ShowDroneQtd droneQtd2 = ShowDroneQtd.valueOf(50);

        assertEquals(droneQtd, droneQtd2);
        assertEquals(droneQtd.hashCode(), droneQtd2.hashCode());
    }

    @Test
    void equalsShouldReturnTrueForSameReference(){
        ShowDroneQtd droneQtd = ShowDroneQtd.valueOf(50);

        assertEquals(droneQtd, droneQtd);
    }

    @Test
    void differentQuantitiesShouldNotBeEqual() {
        ShowDroneQtd droneQtd = ShowDroneQtd.valueOf(50);
        ShowDroneQtd droneQtd2 = ShowDroneQtd.valueOf(45);

        assertNotEquals(droneQtd, droneQtd2);
    }

    @Test
    void notEqualToOtherObjectType(){
        ShowDroneQtd droneQtd = ShowDroneQtd.valueOf(50);

        assertNotEquals(droneQtd, new Object());
    }
}
