package shodrone.DSLVersionManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DSLVersionTest {

    @Test
    void DSLVersionShouldContainProvidedVersion() {
        Version version = Version.valueOf("1.2.3");
        DSLVersion dslVersion = new DSLVersion(version);
        assertEquals("1.2.3", dslVersion.version());
    }

    @Test
    void creatingDSLVersionWithoutVersionShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new DSLVersion(null));
    }

    @Test
    void sameAsShouldReturnTrueForSameObject() {
        Version version = Version.valueOf("1.2.3");
        DSLVersion dslVersion = new DSLVersion(version);
        assertTrue(dslVersion.sameAs(dslVersion));
    }

    @Test
    void sameAsReturnsFalseWhenOtherIsNull() {
        Version version = Version.valueOf("1.2.3");
        DSLVersion dslVersion = new DSLVersion(version);
        assertFalse(dslVersion.sameAs(null));
    }

    @Test
    void identityReturnsNullBeforePersistence() {
        Version version = Version.valueOf("1.2.3");
        DSLVersion dslVersion = new DSLVersion(version);
        assertNull(dslVersion.identity());
    }
}