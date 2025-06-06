package shodrone.dslManagement.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.PluginFileName;

import static org.junit.jupiter.api.Assertions.*;

class DSLPluginTest {
    private PluginFileName fileName;

    @BeforeEach
    void setUp() {
        fileName = PluginFileName.valueOf("plugin.g4");
    }

    @Test
    void DSLPluginShouldContainProvidedFileName() {
        DSLPlugin plugin = new DSLPlugin(fileName);
        assertEquals(fileName.toString(), plugin.fileName());
    }

    @Test
    void creatingDSLPluginWithoutFileNameShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () ->
                new DSLPlugin(null)
        );
    }

    @Test
    void sameAsShouldReturnTrueForSameObject() {
        DSLPlugin plugin = new DSLPlugin(fileName);
        assertTrue(plugin.sameAs(plugin));
    }

    @Test
    void sameAsReturnsFalseWhenOtherIsNull() {
        DSLPlugin plugin = new DSLPlugin(fileName);
        assertFalse(plugin.sameAs(null));
    }

    @Test
    void identityReturnsNullBeforePersistence() {
        DSLPlugin plugin = new DSLPlugin(fileName);
        assertNull(plugin.identity());
    }
}