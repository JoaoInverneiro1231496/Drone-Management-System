package shodrone.figureManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
