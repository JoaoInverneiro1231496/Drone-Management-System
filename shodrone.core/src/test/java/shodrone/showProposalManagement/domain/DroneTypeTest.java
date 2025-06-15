package shodrone.showProposalManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DroneTypeTest {

    @Test
    void valueOfShouldCreateInstanceWithValidType() {
        DroneType droneType = DroneType.valueOf("TypeA");
        assertEquals("TypeA", droneType.toString());
    }

    @Test
    void valueOfShouldCreateInstanceWithAlphanumericType() {
        DroneType droneType = DroneType.valueOf("Type123");
        assertEquals("Type123", droneType.toString());
    }

    @Test
    void valueOfShouldCreateInstanceWithSingleCharacterType() {
        DroneType droneType = DroneType.valueOf("A");
        assertEquals("A", droneType.toString());
    }

    @Test
    void valueOfShouldThrowWithNullType() {
        assertThrows(IllegalArgumentException.class, () -> DroneType.valueOf(null));
    }

    @Test
    void valueOfShouldThrowWithEmptyType() {
        assertThrows(IllegalArgumentException.class, () -> DroneType.valueOf(""));
    }

    @Test
    void valueOfShouldThrowWithBlankType() {
        assertThrows(IllegalArgumentException.class, () -> DroneType.valueOf("   "));
    }

    @Test
    void toStringShouldReturnTypeAsString() {
        DroneType droneType = DroneType.valueOf("DroneTypeX");
        assertEquals("DroneTypeX", droneType.toString());
    }

    @Test
    void equalDroneTypesShouldBeEqual() {
        DroneType droneType1 = DroneType.valueOf("TypeA");
        DroneType droneType2 = DroneType.valueOf("TypeA");
        assertEquals(droneType1, droneType2);
    }

    @Test
    void equalsShouldReturnTrueForSameReference() {
        DroneType droneType = DroneType.valueOf("TypeB");
        assertEquals(droneType, droneType);
    }

    @Test
    void differentDroneTypesShouldNotBeEqual() {
        DroneType droneType1 = DroneType.valueOf("TypeA");
        DroneType droneType2 = DroneType.valueOf("TypeB");
        assertNotEquals(droneType1, droneType2);
    }

    @Test
    void casesSensitiveDroneTypesShouldNotBeEqual() {
        DroneType droneType1 = DroneType.valueOf("TypeA");
        DroneType droneType2 = DroneType.valueOf("typea");
        assertNotEquals(droneType1, droneType2);
    }

    @Test
    void notEqualToOtherObjectType() {
        DroneType droneType = DroneType.valueOf("TypeA");
        assertNotEquals(droneType, new Object());
    }

    @Test
    void equalDroneTypesShouldHaveSameHashCode() {
        DroneType droneType1 = DroneType.valueOf("TypeC");
        DroneType droneType2 = DroneType.valueOf("TypeC");
        assertEquals(droneType1.hashCode(), droneType2.hashCode());
    }
}