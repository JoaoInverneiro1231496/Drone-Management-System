package shodrone.showProposalManagement.domain;

import org.junit.jupiter.api.Test;
import shodrone.common.domain.ShowDroneQtd;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.droneModelManagement.domain.ModelName;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class DroneTypeModelFactoryTest {
    private static DroneModelEntry getDummyDroneModelEntry() {
        return new DroneModelEntry(new DroneModel(ModelName.valueOf("TestModel_A1")), ShowDroneQtd.valueOf(5));
    }

    @Test
    void createValidDataShouldCreateRepresentative() {
        DroneModelEntry entry = getDummyDroneModelEntry();
        DroneTypeModel model = DroneTypeModelFactory.makeDroneTypeModel(entry, "droneTypeA");

        assertNotNull(model);
        assertEquals(entry.droneModel(), model.droneModel());
        assertEquals("droneTypeA", model.droneType());
    }
}
