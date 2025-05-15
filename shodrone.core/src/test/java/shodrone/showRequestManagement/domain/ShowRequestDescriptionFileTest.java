package shodrone.showRequestManagement.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShowRequestDescriptionFileTest {

    @Test
    void validFileNameShouldCreateInstance() {
        ShowRequestDescriptionFile file = new ShowRequestDescriptionFile("example.pdf");

        assertEquals("example.pdf", file.getFileName());
    }

    @Test
    void factoryMethodShouldCreateInstance() {
        ShowRequestDescriptionFile file = ShowRequestDescriptionFile.valueOf("example.txt");

        assertEquals("example.txt", file.getFileName());
    }

    @Test
    void nullFileNameShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> ShowRequestDescriptionFile.valueOf(null));
    }

    @Test
    void invalidExtensionShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> ShowRequestDescriptionFile.valueOf("invalid.jpeg"));
    }

    @Test
    void fileNameWithSpecialCharactersShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> ShowRequestDescriptionFile.valueOf("test@#$.txt"));
    }

    @Test
    void fileNameWithSpacesAndDashesIsValid(){
        ShowRequestDescriptionFile file = new ShowRequestDescriptionFile("example test-some.docx");

        assertEquals("example test-some.docx", file.getFileName());
    }

    @Test
    void equalObjectsShouldBeEqual() {
        ShowRequestDescriptionFile file1 = new ShowRequestDescriptionFile("example.docx");
        ShowRequestDescriptionFile file2 = new ShowRequestDescriptionFile("example.docx");

        assertEquals(file1, file2);
        assertEquals(file1.hashCode(), file2.hashCode());
    }

    @Test
    void unequalObjectsShouldNotBeEqual() {
        ShowRequestDescriptionFile file1 = new ShowRequestDescriptionFile("example.docx");
        ShowRequestDescriptionFile file2 = new ShowRequestDescriptionFile("test.pdf");

        assertNotEquals(file1, file2);
    }

    @Test
    void equalsShouldReturnFalseForDifferentType(){
        ShowRequestDescriptionFile file1 = new ShowRequestDescriptionFile("example.docx");

        assertNotEquals(file1, new Object());
    }

    @Test
    void toStringShouldReturnCorrectString(){
        ShowRequestDescriptionFile file = new ShowRequestDescriptionFile("example.pdf");

        assertEquals("ShowRequestDescriptionFile [fileName=example.pdf]", file.toString());
    }
}
