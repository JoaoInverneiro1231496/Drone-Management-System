package shodrone.dslManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DSLVersionFactoryTest {

    @Test
    void makeDSLVersionReturnsNonNullDSLVersion() {
        DSLVersion dslVersion = DSLVersionFactory.makeDSLVersion("1.0.0", "plugin.g4");
        assertNotNull(dslVersion);
    }

    @Test
    void makeDSLVersionReturnsCorrectDSLVersion() {
        DSLVersion dslVersion = DSLVersionFactory.makeDSLVersion("1.0.0", "plugin.g4");
        assertEquals("1.0.0", dslVersion.version());
    }

    @Test
    void makeDSLVersionReturnsCorrectDSLPlugin() {
        DSLVersion dslVersion = DSLVersionFactory.makeDSLVersion("1.0.0", "plugin.g4");
        assertEquals("plugin.g4", dslVersion.pluginFile());
    }

    @Test
    void makeDSLVersionThrowsOnNullVersion() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion(null, "plugin.g4"));
    }

    @Test
    void makeDSLVersionThrowsOnNullPlugin() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("1.0.0", null));
    }

    @Test
    void makeDSLVersionThrowsOnEmptyVersion() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("", "plugin.g4"));
    }

    @Test
    void makeDSLVersionThrowsOnEmptyPlugin() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("1.0.0", ""));
    }

    @Test
    void makeDSLVersionThrowsWhenVersionIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("Invalid", "plugin.g4"));
    }

    @Test
    void makeDSLVersionThrowsWhenPluginIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("1.0.0", "Invalid"));
    }

    @Test
    void makeDSLVersionThrowsWhenVersionIsMissingParts() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("1.0", "plugin.g4"));
    }

    @Test
    void makeDSLVersionThrowsWhenVersionHasExtraParts() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("1.0.0.0", "plugin.g4"));
    }

    @Test
    void makeDSLVersionThrowsWhenVersionHasNonNumericParts() {
        assertThrows(IllegalArgumentException.class, () -> DSLVersionFactory.makeDSLVersion("a.b.c", "plugin.g4"));
    }
}