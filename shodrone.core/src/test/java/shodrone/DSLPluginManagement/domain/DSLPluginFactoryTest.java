package shodrone.DSLPluginManagement.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.DSLVersionManagement.domain.DSLVersion;
import shodrone.DSLVersionManagement.domain.DSLVersionFactory;

import static org.junit.jupiter.api.Assertions.*;

class DSLPluginFactoryTest {
    private DSLVersion version;

    @BeforeEach
    void setUp() {
        version = DSLVersionFactory.makeDSLVersion("1.0.0");
    }

    @Test
    void makeDSLPluginReturnsNonNull() {
        DSLPlugin plugin = DSLPluginFactory.makeDLSPlugin(version, "plugin.g4");
        assertNotNull(plugin);
    }

    @Test
    void makeDSLPluginReturnsCorrectDSLVersion() {
        DSLPlugin plugin = DSLPluginFactory.makeDLSPlugin(version, "plugin.g4");
        assertEquals(version.version(), plugin.version());
    }

    @Test
    void makeDSLPluginReturnsCorrectFileName() {
        DSLPlugin plugin = DSLPluginFactory.makeDLSPlugin(version, "plugin.g4");
        assertEquals("plugin.g4", plugin.fileName());
    }

    @Test
    void makeDSLVersionThrowsOnNullVersion() {
        assertThrows(IllegalArgumentException.class, () -> DSLPluginFactory.makeDLSPlugin(null, "plugin.g4"));
    }

    @Test
    void makeDSLVersionThrowsOnNullFileName() {
        assertThrows(IllegalArgumentException.class, () -> DSLPluginFactory.makeDLSPlugin(version, null));
    }

    @Test
    void makeDSLVersionThrowsOnEmptyFileName() {
        assertThrows(IllegalArgumentException.class, () -> DSLPluginFactory.makeDLSPlugin(version, ""));
    }

    @Test
    void makeDSLVersionThrowsOnInvalidFileName() {
        assertThrows(IllegalArgumentException.class, () -> DSLPluginFactory.makeDLSPlugin(version, "invalid.txt"));
    }

    @Test
    void makeDSLVersionThrowsWhenFileNameHasSpecialCharacters() {
        assertThrows(IllegalArgumentException.class, () -> DSLPluginFactory.makeDLSPlugin(version, "@#$/.g4"));
    }
}