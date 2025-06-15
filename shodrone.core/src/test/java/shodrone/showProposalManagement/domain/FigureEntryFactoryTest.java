package shodrone.showProposalManagement.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.ShowDroneQtd;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.droneModelManagement.domain.ModelName;
import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.domain.FigureTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class FigureEntryFactoryTest {
    private Figure testFigure;
    private DroneTypeModel testDroneTypeModel;

    @BeforeEach
    void setUp() {
        FigureTest test = new FigureTest();
        test.setUp();
        testFigure = test.createFigure();
        DroneModel droneModel = new DroneModel(ModelName.valueOf("TestModel"));
        DroneModelEntry droneModelEntry = new DroneModelEntry(droneModel, ShowDroneQtd.valueOf(5));
        DroneType droneType = DroneType.valueOf("TypeA");
        testDroneTypeModel = new DroneTypeModel(droneModelEntry, droneType);
    }

    @Test
    void createValidDataShouldCreateRepresentative() {
        FigureEntry entry = FigureEntryFactory.makeFigureEntry(testFigure, 1, List.of(testDroneTypeModel));


        assertNotNull(entry);
        assertEquals(testFigure.name().toString(), entry.figure());
        assertEquals(testDroneTypeModel, entry.droneTypeModels().get(0));
    }
}
