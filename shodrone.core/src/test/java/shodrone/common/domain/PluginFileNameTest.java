package shodrone.common.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PluginFileNameTest {

    @Test
    void valueOfAcceptsValidFileName() {
        PluginFileName fileName = PluginFileName.valueOf("valid.g4");
        assertEquals("valid.g4", fileName.toString());
    }

    @Test
    void valueOfThrowsWhenFileNameIsNull() {
        assertThrows(IllegalArgumentException.class, () -> PluginFileName.valueOf(null));
    }

    @Test
    void valueOfThrowsWhenFileNameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> PluginFileName.valueOf(""));
    }

    @Test
    void valueOfThrowsWhenFileNameIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> PluginFileName.valueOf("invalid.txt"));
    }

    @Test
    void valueOfThrowsWhenFileNameHasSpecialCharacters() {
        assertThrows(IllegalArgumentException.class, () -> PluginFileName.valueOf("@#$/.g4"));
    }

    @Test
    void equalsReturnsTrueForSameFileName() {
        PluginFileName file1 = PluginFileName.valueOf("valid.g4");
        PluginFileName file2 = PluginFileName.valueOf("valid.g4");
        assertEquals(file1, file2);
    }

    @Test
    void equalsShouldReturnTrueForSameObject() {
        PluginFileName file = PluginFileName.valueOf("valid.g4");
        assertEquals(file, file);
    }

    @Test
    void equalsReturnsFalseForDifferentFileName() {
        PluginFileName file1 = PluginFileName.valueOf("valid.g4");
        PluginFileName file2 = PluginFileName.valueOf("different.g4");
        assertNotEquals(file1, file2);
    }

    @Test
    void equalsReturnsFalseForOtherObjectType() {
        PluginFileName file = PluginFileName.valueOf("valid.g4");
        assertNotEquals(file, new Object());
    }

    @Test
    void hashCodeIsEqualForSameFileName() {
        PluginFileName file1 = PluginFileName.valueOf("valid.g4");
        PluginFileName file2 = PluginFileName.valueOf("valid.g4");
        assertEquals(file1.hashCode(), file2.hashCode());
    }
}