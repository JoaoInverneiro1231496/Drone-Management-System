package shodrone.figureManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


/**
 * Unit tests for the FigureKeyword class.
 *
 * This test file validates creation, equality, and identity logic for keywords.
 *
 * Test Index:
 *
 * 1. validKeywordShouldCreateInstance()
 *      Verifies keyword is properly created with valid input.
 *
 * 2. emptyKeywordShouldThrowException()
 *      Ensures empty keyword throws an IllegalArgumentException.
 *
 * 3. nullKeywordShouldThrowException()
 *      Ensures null keyword throws an IllegalArgumentException.
 *
 * 4. equalKeywordsShouldBeEqual()
 *      Checks that two equal keywords are considered equal.
 *
 * 5. differentKeywordsShouldNotBeEqual()
 *      Ensures keywords with different values are not equal.
 *
 * 6. equalsShouldReturnTrueForSameReference()
 *      Confirms equals returns true for same reference.
 *
 * 7. notEqualToOtherObjectType()
 *      Validates keyword is not equal to a different object type.
 *
 * 8. sameAsShouldReturnTrueForSameIdentity()
 *      Verifies sameAs logic for identical keyword value.
 *
 * 9. sameAsShouldReturnFalseForDifferentIdentity()
 *      Ensures sameAs returns false for differing values.
 *
 * 10. identityShouldReturnKeyword()
 *      Validates identity method returns correct string.
 *
 * Note:
 * - Not 100% coverage due to the protected no-args constructor for JPA only.
 */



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

    /* Not 100% coverage since it's not possible to test the protected no-args
    constructor for JPA use only.
     */
}
