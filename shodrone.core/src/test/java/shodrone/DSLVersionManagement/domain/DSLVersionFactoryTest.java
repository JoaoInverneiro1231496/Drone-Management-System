package shodrone.DSLVersionManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DSLVersionFactoryTest {

    @Test
    void makeDSLVersionReturnsNonNullDSLVersion() {
        DSLVersion dslVersion = DSLVersionFactory.makeDSLVersion("1.0.0");
        assertNotNull(dslVersion);
    }

    @Test
    void makeDSLVersionReturnsCorrectDSLVersion() {
        DSLVersion dslVersion = DSLVersionFactory.makeDSLVersion("1.0.0");
        assertEquals("1.0.0", dslVersion.version());
    }

    @Test
    void makeDSLVersionThrowsOnNullInput() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion(null));
    }

    @Test
    void makeDSLVersionThrowsOnEmptyInput() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion(""));
    }

    @Test
    void makeDSLVersionThrowsWhenVersionIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("Invalid"));
    }

    @Test
    void makeDSLVersionThrowsWhenVersionIsMissingParts() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("1.0"));
    }

    @Test
    void makeDSLVersionThrowsWhenVersionHasExtraParts() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("1.0.0.0"));
    }

    @Test
    void makeDSLVersionThrowsWhenVersionHasNonNumericParts() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("a.b.c"));
    }
}