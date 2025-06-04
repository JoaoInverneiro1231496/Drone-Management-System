package shodrone.figureManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


/**
 * Unit tests for the FigureDSL class.
 *
 * This test file validates correct behavior of the FigureDSL value object
 * creation.
 *
 * Test Index:
 *
 * 1. validDSLFileNameShouldCreateInstance()
 *      Verifies that a valid filename creates a proper instance.
 *
 * 2. emptyDSLFileNameShouldThrowException()
 *      Validates that an empty filename throws an IllegalArgumentException.
 *
 * 3. nullDSLFileNameShouldThrowException()
 *      Validates that a null filename throws an IllegalArgumentException.
 *
 * 4. notTxtDSLFileShouldThrowException()
 *      Validates that a filename that's not a .txt file throws an
 *      IllegalArgumentException.
 *
 *
 * Note:
 * - Not 100% coverage due to the protected no-args constructor for JPA only.
 */


public class FigureDSLTest {

    @Test
    void validDSLFileNameShouldCreateInstance() {
        FigureDSL dsl = FigureDSL.valueOf("dslFile.txt");
        assertEquals("dslFile.txt", dsl.toString());
    }

    @Test
    void emptyDSLFileNameShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> FigureDSL.valueOf(""));
    }

    @Test
    void nullDSLFileNameShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> FigureDSL.valueOf(null));
    }

    @Test
    void notTxtDSLFileShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> FigureDSL.valueOf("exemploErrado.pdf"));
    }

}
