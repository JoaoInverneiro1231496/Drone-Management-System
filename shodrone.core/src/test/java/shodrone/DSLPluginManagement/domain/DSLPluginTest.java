package shodrone.DSLPluginManagement.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.DSLVersionManagement.domain.DSLVersion;
import shodrone.DSLVersionManagement.domain.DSLVersionFactory;
import shodrone.common.domain.PluginFileName;

import static org.junit.jupiter.api.Assertions.*;

class DSLPluginTest {
    private DSLVersion version;
    private PluginFileName fileName;

    @BeforeEach
    void setUp() {
        version = DSLVersionFactory.makeDSLVersion("1.0.0");
        fileName = PluginFileName.valueOf("plugin.g4");
    }

    @Test
    void DSLPluginShouldContainProvidedVersion() {
        DSLPlugin plugin = new DSLPlugin(version, fileName);
        assertEquals(version.version(), plugin.version());
    }

    @Test
    void DSLPluginShouldContainProvidedFileName() {
        DSLPlugin plugin = new DSLPlugin(version, fileName);
        assertEquals(fileName.toString(), plugin.fileName());
    }

    @Test
    void creatingDSLPluginWithoutVersionShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () ->
                new DSLPlugin(null, fileName)
        );
    }

    @Test
    void creatingDSLPluginWithoutFileNameShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () ->
                new DSLPlugin(version, null)
        );
    }

    @Test
    void sameAsShouldReturnTrueForSameObject() {
        DSLPlugin plugin = new DSLPlugin(version, fileName);
        assertTrue(plugin.sameAs(plugin));
    }

    @Test
    void sameAsReturnsFalseWhenOtherIsNull() {
        DSLPlugin plugin = new DSLPlugin(version, fileName);
        assertFalse(plugin.sameAs(null));
    }

    @Test
    void identityReturnsNullBeforePersistence() {
        DSLPlugin plugin = new DSLPlugin(version, fileName);
        assertNull(plugin.identity());
    }
}