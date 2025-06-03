package shodrone.DSLVersionManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VersionTest {

    @Test
    void valueOfAcceptsValidVersion() {
        Version version = Version.valueOf("1.0.0");
        assertEquals("1.0.0", version.toString());
    }

    @Test
    void valueOfThrowsWhenVersionIsNull() {
        assertThrows(IllegalArgumentException.class, () -> Version.valueOf(null));
    }

    @Test
    void valueOfThrowsWhenVersionIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> Version.valueOf(""));
    }

    @Test
    void valueOfThrowsWhenVersionIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> Version.valueOf("invalid"));
    }

    @Test
    void valueOfThrowsWhenVersionIsMissingParts() {
        assertThrows(IllegalArgumentException.class, () -> Version.valueOf("1.0"));
    }

    @Test
    void valueOfThrowsWhenVersionHasExtraParts() {
        assertThrows(IllegalArgumentException.class, () -> Version.valueOf("1.0.0.0"));
    }

    @Test
    void valueOfThrowsWhenVersionHasNonNumericParts() {
        assertThrows(IllegalArgumentException.class, () -> Version.valueOf("a.b.c"));
    }

    @Test
    void equalsReturnsTrueForSameVersion() {
        Version v1 = Version.valueOf("2.3.4");
        Version v2 = Version.valueOf("2.3.4");
        assertEquals(v1, v2);
    }

    @Test
    void equalsShouldReturnTrueForSameObject() {
        Version version = Version.valueOf("2.3.4");
        assertEquals(version, version);
    }

    @Test
    void equalsReturnsFalseForDifferentVersions() {
        Version v1 = Version.valueOf("1.2.3");
        Version v2 = Version.valueOf("4.5.6");
        assertNotEquals(v1, v2);
    }

    @Test
    void equalsReturnsFalseForOtherObjectType() {
        Version version = Version.valueOf("2.3.4");
        assertNotEquals(version, new Object());
    }

    @Test
    void hashCodeIsEqualForSameVersions() {
        Version v1 = Version.valueOf("7.8.9");
        Version v2 = Version.valueOf("7.8.9");
        assertEquals(v1.hashCode(), v2.hashCode());
    }
}