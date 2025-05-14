package shodrone.figureManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FigureKeywordTest {

    @Test
    void validKeywordShouldCreateInstance() {
        FigureKeyword keyword = FigureKeyword.valueOf("Keyword");
        assertEquals("Keyword", keyword.toString());
        assertNotNull(keyword);
    }

    @Test
    void emptyKeywordShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> FigureKeyword.valueOf(""));
    }

    @Test
    void nullKeywordShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> FigureKeyword.valueOf(null));
    }

    @Test
    void equalKeywordsShouldBeEqual() {
        FigureKeyword keyword1 = FigureKeyword.valueOf("Keyword");
        FigureKeyword keyword2 = FigureKeyword.valueOf("Keyword");

        assertEquals(keyword1, keyword2);
        assertEquals(keyword1.hashCode(), keyword2.hashCode());
    }

    @Test
    void differentKeywordsShouldNotBeEqual() {
        FigureKeyword keyword1 = FigureKeyword.valueOf("Keyword1");
        FigureKeyword keyword2 = FigureKeyword.valueOf("Keyword2");

        assertNotEquals(keyword1, keyword2);
        assertNotEquals(keyword1.hashCode(), keyword2.hashCode());
    }

    @Test
    void equalsShouldReturnTrueForSameReference() {
        FigureKeyword keyword = FigureKeyword.valueOf("Keyword1");
        assertEquals(keyword, keyword);
    }

    @Test
    void notEqualToOtherObjectType() {
        FigureKeyword keyword = FigureKeyword.valueOf("Keyword1");
        assertNotEquals(keyword, new Object());
    }

    @Test
    void sameAsShouldReturnTrueForSameIdentity() {
        FigureKeyword keyword1 = FigureKeyword.valueOf("Keyword");
        FigureKeyword keyword2 = FigureKeyword.valueOf("Keyword");

        assertTrue(keyword1.sameAs(keyword2));
    }

    @Test
    void sameAsShouldReturnFalseForDifferentIdentity() {
        FigureKeyword keyword1 = FigureKeyword.valueOf("Keyword1");
        FigureKeyword keyword2 = FigureKeyword.valueOf("Keyword2");

        assertFalse(keyword1.sameAs(keyword2));
    }

    @Test
    void identityShouldReturnKeyword() {
        FigureKeyword keyword = FigureKeyword.valueOf("Keyword");
        assertEquals("Keyword", keyword.identity());
    }
}
