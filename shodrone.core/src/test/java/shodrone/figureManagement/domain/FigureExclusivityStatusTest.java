package shodrone.figureManagement.domain;

import org.junit.jupiter.api.Test;

import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.*;


/**
 * Unit tests for the FigureExclusivityStatus class.
 *
 * This test file validates correct behavior of the exclusivity logic
 * based on start and end dates, and ensures equality checks.
 *
 * Test Index:
 *
 * 1. publicStatusShouldHaveNullDates()
 *      Validates that public status results when both dates are null.
 *
 * 2. lifetimePrivateStatusShouldHaveStartDateOnly()
 *      Validates a private status when only a start date is provided.
 *
 * 3. temporaryPrivateStatusShouldBePrivateIfEndDateInFuture()
 *      Ensures status is private when end date is in the future.
 *
 * 4. temporaryPrivateStatusShouldBePublicIfEndDateInPast()
 *      Ensures status is public when end date is in the past.
 *
 * 5. endDateBeforeStartDateShouldThrowException()
 *      Verifies that an end date before start date throws an exception.
 *
 * 6. endDateWithNullStartDateShouldThrowException()
 *      Verifies that a null start date with non-null end date is invalid.
 *
 * 7. equalStatusesShouldBeEqual()
 *      Validates equality logic of two same statuses.
 *
 * 8. differentStatusesShouldNotBeEqual()
 *      Verifies that differing statuses are not equal.
 *
 * 9. equalsShouldReturnFalseForOtherObjectType()
 *      Ensures equals returns false with another object type.
 *
 * 10. equalsShouldReturnTrueForSameReference()
 *      Validates equals method for same object reference.
 *
 * Note:
 * - Not 100% coverage due to the protected no-args constructor for JPA only.
 */


public class FigureExclusivityStatusTest {

    @Test
    void publicStatusShouldHaveNullDates() {
        FigureExclusivityStatus status = FigureExclusivityStatus.valueOf(null, null);

        assertTrue(status.isPublic());
        assertNull(status.startDate());
        assertNull(status.endDate());
        assertEquals("Public", status.toString());
    }

    @Test
    void lifetimePrivateStatusShouldHaveStartDateOnly() {
        Calendar startDate = Calendar.getInstance();
        FigureExclusivityStatus status = FigureExclusivityStatus.valueOf(startDate, null);

        assertFalse(status.isPublic());
        assertEquals(startDate, status.startDate());
        assertNull(status.endDate());
        assertEquals("Private", status.toString());
    }

    @Test
    void temporaryPrivateStatusShouldBePrivateIfEndDateInFuture() {
        Calendar startDate = Calendar.getInstance();
        Calendar endDate = Calendar.getInstance();
        endDate.add(Calendar.DATE, 5); // 5 dias no futuro

        FigureExclusivityStatus status = FigureExclusivityStatus.valueOf(startDate, endDate);

        assertFalse(status.isPublic());
        assertEquals("Private", status.toString());
    }

    @Test
    void temporaryPrivateStatusShouldBePublicIfEndDateInPast() {
        Calendar startDate = Calendar.getInstance();
        startDate.add(Calendar.DATE, -10); // 10 dias atrás
        Calendar endDate = Calendar.getInstance();
        endDate.add(Calendar.DATE, -1); // já terminou ontem

        FigureExclusivityStatus status = FigureExclusivityStatus.valueOf(startDate, endDate);

        assertTrue(status.isPublic());
        assertEquals("Public", status.toString());
    }

    @Test
    void endDateBeforeStartDateShouldThrowException() {
        Calendar startDate = Calendar.getInstance();
        Calendar endDate = Calendar.getInstance();
        endDate.add(Calendar.DATE, -1); // antes do startDate

        assertThrows(IllegalArgumentException.class,
                () -> FigureExclusivityStatus.valueOf(startDate, endDate));
    }

    @Test
    void endDateWithNullStartDateShouldThrowException() {
        Calendar endDate = Calendar.getInstance();

        assertThrows(IllegalArgumentException.class,
                () -> FigureExclusivityStatus.valueOf(null, endDate));
    }

    @Test
    void equalStatusesShouldBeEqual() {
        Calendar startDate = Calendar.getInstance();
        Calendar endDate = Calendar.getInstance();
        endDate.add(Calendar.HOUR, 3);

        FigureExclusivityStatus status1 = FigureExclusivityStatus.valueOf(startDate, endDate);
        FigureExclusivityStatus status2 = FigureExclusivityStatus.valueOf(
                (Calendar) startDate.clone(), (Calendar) endDate.clone());

        assertEquals(status1, status2);
        assertEquals(status1.hashCode(), status2.hashCode());
    }

    @Test
    void differentStatusesShouldNotBeEqual() {
        Calendar startDate = Calendar.getInstance();

        FigureExclusivityStatus status1 = FigureExclusivityStatus.valueOf(startDate, null);
        FigureExclusivityStatus status2 = FigureExclusivityStatus.valueOf(null, null);

        assertNotEquals(status1, status2);
    }

    @Test
    void equalsShouldReturnFalseForOtherObjectType() {
        FigureExclusivityStatus status = FigureExclusivityStatus.valueOf(null, null);
        assertNotEquals(status, "not a status");
    }

    @Test
    void equalsShouldReturnTrueForSameReference() {
        FigureExclusivityStatus status = FigureExclusivityStatus.valueOf(null, null);
        assertEquals(status, status);
    }

    /* Not 100% coverage since it's not possible to test the protected no-args
    constructor for JPA use only.
     */
}
