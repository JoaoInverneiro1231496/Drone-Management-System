package shodrone.showProposalManagement.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.ShowDroneQtd;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.droneModelManagement.domain.ModelName;

import static org.junit.jupiter.api.Assertions.*;

class DroneTypeModelTest {

    private DroneModelEntry testModelEntry;
    private DroneType testDroneType;
    private DroneModel testDroneModel;

    @BeforeEach
    void setUp() {
        testDroneModel = new DroneModel(ModelName.valueOf("TestModel"));
        testModelEntry = new DroneModelEntry(testDroneModel, ShowDroneQtd.valueOf(10));
        testDroneType = DroneType.valueOf("TypeA");
    }

    @Test
    void constructorShouldCreateNonNullDroneTypeModel() {
        DroneTypeModel droneTypeModel = new DroneTypeModel(testModelEntry, testDroneType);

        assertNotNull(droneTypeModel);
    }

    @Test
    void constructorShouldCreateDroneTypeModelWithValidDroneModelEntry() {
        DroneTypeModel droneTypeModel = new DroneTypeModel(testModelEntry, testDroneType);

        assertEquals(testModelEntry.droneModel(), droneTypeModel.droneModel());
    }

    @Test
    void constructorShouldCreateDroneTypeModelWithValidDroneType() {
        DroneTypeModel droneTypeModel = new DroneTypeModel(testModelEntry, testDroneType);

        assertEquals(testDroneType.toString(), droneTypeModel.droneType());
    }

    @Test
    void constructorShouldThrowWithNullModelEntry() {
        assertThrows(IllegalArgumentException.class,
                () -> new DroneTypeModel(null, testDroneType));
    }

    @Test
    void constructorShouldThrowWithNullDroneType() {
        assertThrows(IllegalArgumentException.class,
                () -> new DroneTypeModel(testModelEntry, null));
    }

    @Test
    void modelEntryShouldReturnCorrectValue() {
        DroneTypeModel droneTypeModel = new DroneTypeModel(testModelEntry, testDroneType);
        assertEquals(testModelEntry.droneModel(), droneTypeModel.droneModel());
    }

    @Test
    void droneTypeShouldReturnCorrectValue() {
        DroneTypeModel droneTypeModel = new DroneTypeModel(testModelEntry, testDroneType);
        assertEquals(testDroneType.toString(), droneTypeModel.droneType());
    }

    @Test
    void droneModelShouldReturnCorrectValue() {
        DroneTypeModel droneTypeModel = new DroneTypeModel(testModelEntry, testDroneType);
        assertEquals(testDroneModel.getName(), droneTypeModel.droneModel());
    }

    @Test
    void identityShouldReturnNullBeforePersistence() {
        DroneTypeModel droneTypeModel = new DroneTypeModel(testModelEntry, testDroneType);
        assertNull(droneTypeModel.identity());
    }

    @Test
    void sameAsShouldReturnTrueForSameReference() {
        DroneTypeModel droneTypeModel = new DroneTypeModel(testModelEntry, testDroneType);
        assertTrue(droneTypeModel.sameAs(droneTypeModel));
    }

    @Test
    void sameAsShouldReturnFalseForNull() {
        DroneTypeModel droneTypeModel = new DroneTypeModel(testModelEntry, testDroneType);
        assertFalse(droneTypeModel.sameAs(null));
    }

    @Test
    void sameAsShouldReturnFalseForDifferentObjectType() {
        DroneTypeModel droneTypeModel = new DroneTypeModel(testModelEntry, testDroneType);
        assertFalse(droneTypeModel.sameAs(new Object()));
    }

    @Test
    void equalsShouldReturnTrueForSameReference() {
        DroneTypeModel droneTypeModel = new DroneTypeModel(testModelEntry, testDroneType);
        assertEquals(droneTypeModel, droneTypeModel);
    }

    @Test
    void equalsShouldReturnFalseForNull() {
        DroneTypeModel droneTypeModel = new DroneTypeModel(testModelEntry, testDroneType);
        assertNotEquals(droneTypeModel, null);
    }

    @Test
    void equalsShouldReturnFalseForDifferentObjectType() {
        DroneTypeModel droneTypeModel = new DroneTypeModel(testModelEntry, testDroneType);
        assertNotEquals(droneTypeModel, new Object());
    }

    @Test
    void hashCodeShouldBeConsistent() {
        DroneTypeModel droneTypeModel = new DroneTypeModel(testModelEntry, testDroneType);
        int hashCode1 = droneTypeModel.hashCode();
        int hashCode2 = droneTypeModel.hashCode();
        assertEquals(hashCode1, hashCode2);
    }

    @Test
    void droneTypeModelWithDifferentModelEntriesShouldBeDifferent() {
        DroneModel anotherDroneModel = new DroneModel(ModelName.valueOf("AnotherModel"));
        DroneModelEntry anotherModelEntry = new DroneModelEntry(anotherDroneModel, ShowDroneQtd.valueOf(5));

        DroneTypeModel droneTypeModel1 = new DroneTypeModel(testModelEntry, testDroneType);
        DroneTypeModel droneTypeModel2 = new DroneTypeModel(anotherModelEntry, testDroneType);

        assertNotEquals(droneTypeModel1.droneModel(), droneTypeModel2.droneModel());
    }

    @Test
    void droneTypeModelWithDifferentDroneTypesShouldBeDifferent() {
        DroneType anotherDroneType = DroneType.valueOf("TypeB");

        DroneTypeModel droneTypeModel1 = new DroneTypeModel(testModelEntry, testDroneType);
        DroneTypeModel droneTypeModel2 = new DroneTypeModel(testModelEntry, anotherDroneType);

        assertNotEquals(droneTypeModel1.droneType(), droneTypeModel2.droneType());
    }
}