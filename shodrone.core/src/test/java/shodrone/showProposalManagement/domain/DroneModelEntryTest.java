package shodrone.showProposalManagement.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.droneModelManagement.domain.ModelName;

import static org.junit.jupiter.api.Assertions.*;

class DroneModelEntryTest {

    private DroneModel model;
    private DroneModelEntry entry;

    @BeforeEach
    void setUp() {
        model = new DroneModel(ModelName.valueOf("TestModel_A1"));

        entry = new DroneModelEntry(model, 50);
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
        assertThrows(IllegalArgumentException.class, () -> new DroneModelEntry(null, 80));
    }

    @Test
    void creatingEntryWithZeroQuantityShouldThrowException(){
        assertThrows(IllegalArgumentException.class, () -> new DroneModelEntry(model, 0));
    }

    @Test
    void creatingEntryWithNegativeQuantityShouldThrowException(){
        assertThrows(IllegalArgumentException.class, () -> new DroneModelEntry(model, -5));
    }

    @Test
    void sameModelSameQuantityShouldBeEqual(){
        DroneModelEntry newEntry = new DroneModelEntry(model, 50);
        assertEquals(entry, newEntry);
    }

    @Test
    void sameModelDifferentQuantityShouldNotBeEqual(){
        DroneModelEntry newEntry = new DroneModelEntry(model, 90);
        assertNotEquals(entry, newEntry);
    }

    @Test
    void notEqualToOtherObjectType(){
        assertNotEquals(entry, new Object());
    }

    @Test
    void hashCodeShouldBeEqual(){
        DroneModelEntry newEntry = new DroneModelEntry(model, 50);
        assertEquals(entry.hashCode(), newEntry.hashCode());
    }

    @Test
    void toStringShouldContainModelAndQuantity(){
        String result = entry.toString();
        assertTrue(result.contains("DroneModelEntry") && result.contains("50"));
    }

}
