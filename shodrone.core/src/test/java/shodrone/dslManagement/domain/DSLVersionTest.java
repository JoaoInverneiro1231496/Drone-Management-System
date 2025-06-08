package shodrone.dslManagement.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.PluginFileName;

import static org.junit.jupiter.api.Assertions.*;

class DSLVersionTest {
    private Version version;
    private DSLPlugin plugin;

    @BeforeEach
    void setUp() {
        version = Version.valueOf("1.0.0");
        plugin = new DSLPlugin(PluginFileName.valueOf("plugin.g4"));
    }

    @Test
    void DSLVersionShouldContainProvidedVersion() {
        DSLVersion dslVersion = new DSLVersion(version, plugin);
        assertEquals(version.toString(), dslVersion.version());
    }

    @Test
    void DSLVersionShouldContainProvidedPlugin() {
        DSLVersion dslVersion = new DSLVersion(version, plugin);
        assertEquals(plugin.fileName(), dslVersion.pluginFile());
    }

    @Test
    void creatingDSLVersionWithoutVersionShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new DSLVersion(null, plugin));
    }

    @Test
    void creatingDSLVersionWithoutPluginShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new DSLVersion(version, null));
    }

    @Test
    void sameAsShouldReturnTrueForSameObject() {
        DSLVersion dslVersion = new DSLVersion(version, plugin);
        assertTrue(dslVersion.sameAs(dslVersion));
    }

    @Test
    void sameAsReturnsFalseWhenOtherIsNull() {
        DSLVersion dslVersion = new DSLVersion(version, plugin);
        assertFalse(dslVersion.sameAs(null));
    }

    @Test
    void identityReturnsNullBeforePersistence() {
        DSLVersion dslVersion = new DSLVersion(version, plugin);
        assertNull(dslVersion.identity());
    }
}