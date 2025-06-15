package shodrone.showProposalManagement.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.ShowDroneQtd;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.droneModelManagement.domain.ModelName;
import shodrone.figureManagement.domain.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class FigureEntryTest {

    private Figure testFigure;
    private FigurePosition testPosition;
    private List<DroneTypeModel> testDroneTypeModels;
    private DroneModelEntry droneModelEntry;

    @BeforeEach
    void setUp() {
        FigureTest figureTest = new FigureTest();
        figureTest.setUp();
        testFigure = figureTest.createFigure();

        // Create test position
        testPosition = FigurePosition.valueOf(1);

        // Create test drone type models list
        DroneModel droneModel = new DroneModel(ModelName.valueOf("TestModel"));
        droneModelEntry = new DroneModelEntry(droneModel, ShowDroneQtd.valueOf(5));
        DroneType droneType = DroneType.valueOf("TypeA");
        DroneTypeModel droneTypeModel = new DroneTypeModel(droneModelEntry, droneType);

        testDroneTypeModels = new ArrayList<>();
        testDroneTypeModels.add(droneTypeModel);
    }

    @Test
    void constructorShouldCreateValidFigureEntry() {
        FigureEntry figureEntry = new FigureEntry(testFigure, testPosition, testDroneTypeModels);

        assertNotNull(figureEntry);
        assertEquals(testFigure.name().toString(), figureEntry.figure());
        assertEquals(testPosition.position(), figureEntry.figurePosition());
        assertEquals(testDroneTypeModels, figureEntry.droneTypeModels());
    }

    @Test
    void constructorShouldThrowWithNullFigure() {
        assertThrows(IllegalArgumentException.class,
                () -> new FigureEntry(null, testPosition, testDroneTypeModels));
    }

    @Test
    void constructorShouldThrowWithNullPosition() {
        assertThrows(IllegalArgumentException.class,
                () -> new FigureEntry(testFigure, null, testDroneTypeModels));
    }

    @Test
    void constructorShouldThrowWithNullDroneTypeModels() {
        assertThrows(IllegalArgumentException.class,
                () -> new FigureEntry(testFigure, testPosition, null));
    }

    @Test
    void constructorShouldThrowWithEmptyDroneTypeModels() {
        List<DroneTypeModel> emptyList = new ArrayList<>();
        assertThrows(IllegalArgumentException.class,
                () -> new FigureEntry(testFigure, testPosition, emptyList));
    }

    @Test
    void figureShouldReturnCorrectFigureName() {
        FigureEntry figureEntry = new FigureEntry(testFigure, testPosition, testDroneTypeModels);
        assertEquals(testFigure.name().toString(), figureEntry.figure());
    }

    @Test
    void figurePositionShouldReturnCorrectPosition() {
        FigureEntry figureEntry = new FigureEntry(testFigure, testPosition, testDroneTypeModels);
        assertEquals(testPosition.position(), figureEntry.figurePosition());
    }

    @Test
    void droneTypeModelsShouldReturnCorrectList() {
        FigureEntry figureEntry = new FigureEntry(testFigure, testPosition, testDroneTypeModels);
        assertEquals(testDroneTypeModels, figureEntry.droneTypeModels());
    }

    @Test
    void identityShouldReturnNullBeforePersistence() {
        FigureEntry figureEntry = new FigureEntry(testFigure, testPosition, testDroneTypeModels);
        assertNull(figureEntry.identity());
    }

    @Test
    void sameAsShouldReturnTrueForSameReference() {
        FigureEntry figureEntry = new FigureEntry(testFigure, testPosition, testDroneTypeModels);
        assertTrue(figureEntry.sameAs(figureEntry));
    }

    @Test
    void sameAsShouldReturnFalseForNull() {
        FigureEntry figureEntry = new FigureEntry(testFigure, testPosition, testDroneTypeModels);
        assertFalse(figureEntry.sameAs(null));
    }

    @Test
    void sameAsShouldReturnFalseForDifferentObjectType() {
        FigureEntry figureEntry = new FigureEntry(testFigure, testPosition, testDroneTypeModels);
        assertFalse(figureEntry.sameAs(new Object()));
    }

    @Test
    void equalsShouldReturnTrueForSameReference() {
        FigureEntry figureEntry = new FigureEntry(testFigure, testPosition, testDroneTypeModels);
        assertEquals(figureEntry, figureEntry);
    }

    @Test
    void equalsShouldReturnFalseForNull() {
        FigureEntry figureEntry = new FigureEntry(testFigure, testPosition, testDroneTypeModels);
        assertNotEquals(figureEntry, null);
    }

    @Test
    void equalsShouldReturnFalseForDifferentObjectType() {
        FigureEntry figureEntry = new FigureEntry(testFigure, testPosition, testDroneTypeModels);
        assertNotEquals(figureEntry, new Object());
    }

    @Test
    void toStringShouldReturnFormattedString() {
        FigureEntry figureEntry = new FigureEntry(testFigure, testPosition, testDroneTypeModels);
        String result = figureEntry.toString();

        assertEquals("FigureEntry: " + testFigure.name() + ", " + testPosition, result);
    }

    @Test
    void hashCodeShouldBeConsistent() {
        FigureEntry figureEntry = new FigureEntry(testFigure, testPosition, testDroneTypeModels);
        int hashCode1 = figureEntry.hashCode();
        int hashCode2 = figureEntry.hashCode();
        assertEquals(hashCode1, hashCode2);
    }
}