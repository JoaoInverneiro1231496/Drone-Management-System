package shodrone.showProposalManagement.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.ShowDroneQtd;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.droneModelManagement.domain.ModelName;

import static org.junit.jupiter.api.Assertions.*;

class DroneModelEntryTest {

    private DroneModel model;
    private DroneModelEntry entry;

    @BeforeEach
    void setUp() {
        model = new DroneModel(ModelName.valueOf("TestModel_A1"));

        entry = DroneModelEntry.valueOf(model, 50);
    }

    @Test
    void entryShouldReturnCorrectModel() {
        assertEquals(model.getName(), entry.droneModel());
    }

    @Test
    void entryShouldReturnCorrectQuantity(){
        assertEquals(50, entry.quantity());
    }

    @Test
    void creatingEntryWithNullModelShouldThrowException(){
        assertThrows(IllegalArgumentException.class, () -> DroneModelEntry.valueOf(null, 40));
    }

    @Test
    void creatingEntryWithZeroQuantityShouldThrowException(){
        assertThrows(IllegalArgumentException.class, () -> DroneModelEntry.valueOf(model, 0));
    }

    @Test
    void creatingEntryWithNegativeQuantityShouldThrowException(){
        assertThrows(IllegalArgumentException.class, () -> DroneModelEntry.valueOf(model, -3));
    }

    @Test
    void sameModelSameQuantityShouldBeEqual(){
        DroneModelEntry newEntry = DroneModelEntry.valueOf(model, 50);
        assertTrue(newEntry.sameAs(entry));
    }

    @Test
    void sameModelDifferentQuantityShouldNotBeEqual(){
        DroneModelEntry newEntry = DroneModelEntry.valueOf(model, 90);
        assertNotEquals(entry, newEntry);
    }

    @Test
    void notEqualToOtherObjectType(){
        assertNotEquals(entry, new Object());
    }

    @Test
    void identityReturnsNullBeforePersistence(){
        assertNull(entry.identity());
    }

    @Test
    void toStringShouldContainModelAndQuantity(){
        String result = entry.toString();
        assertTrue(result.contains("TestModel_A1") && result.contains("50"));
    }

}
