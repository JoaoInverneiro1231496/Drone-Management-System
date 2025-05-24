package shodrone.showRequestManagement.domain;

import org.junit.jupiter.api.Test;
import shodrone.common.domain.ShowDroneQtd;

import static org.junit.jupiter.api.Assertions.*;

class ShowDroneQtdTest {

    @Test
    void validQuantityShouldCreateInstance() {
        ShowDroneQtd droneQtd = ShowDroneQtd.valueOf(50);

        assertEquals("DroneQtd: 50", droneQtd.toString());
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
