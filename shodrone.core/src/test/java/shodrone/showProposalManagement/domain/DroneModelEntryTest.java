package shodrone.showProposalManagement.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.ShowDroneQtd;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.droneModelManagement.domain.ModelName;

import static org.junit.jupiter.api.Assertions.*;

class DroneModelEntryTest {

    private DroneModel model;
    private ShowDroneQtd quantity;
    private DroneModelEntry entry;

    @BeforeEach
    void setUp() {
        model = new DroneModel(ModelName.valueOf("TestModel_A1"));
        quantity = ShowDroneQtd.valueOf(50);

        entry = new DroneModelEntry(model, quantity);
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
        assertThrows(IllegalArgumentException.class, () -> new DroneModelEntry(null, quantity));
    }

    @Test
    void creatingEntryWithZeroQuantityShouldThrowException(){
        assertThrows(IllegalArgumentException.class, () -> new DroneModelEntry(model, ShowDroneQtd.valueOf(0)));
    }

    @Test
    void creatingEntryWithNegativeQuantityShouldThrowException(){
        assertThrows(IllegalArgumentException.class, () -> new DroneModelEntry(model, ShowDroneQtd.valueOf(-3)));
    }

    @Test
    void sameModelSameQuantityShouldBeEqual(){
        DroneModelEntry newEntry = new DroneModelEntry(model, quantity);
        assertTrue(newEntry.sameAs(entry));
    }

    @Test
    void sameModelDifferentQuantityShouldNotBeEqual(){
        DroneModelEntry newEntry = new DroneModelEntry(model, ShowDroneQtd.valueOf(90));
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
