package shodrone.figureManagement.domain;

import org.junit.jupiter.api.Test;

import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.*;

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
}
