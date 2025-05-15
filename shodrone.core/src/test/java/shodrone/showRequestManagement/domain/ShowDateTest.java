package shodrone.showRequestManagement.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import static org.junit.jupiter.api.Assertions.*;

class ShowDateTest {

    @Test
    void validateDateTimeShouldCreateInstance() {
        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(20, 30);

        ShowDate showDate = new ShowDate(date, time);

        assertEquals(date, showDate.getDate());
        assertEquals(time, showDate.getTime());
    }

    @Test
    void valueOfShouldCreateFromValidString() {
        String dateStr = LocalDate.now().plusDays(1).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        ShowDate date = ShowDate.valueOf(dateStr, "15:00");

        assertEquals("15:00", date.getTime().toString());
    }

    @Test
    void nullDateShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowDate(null, LocalTime.of(20, 30)));
    }

    @Test
    void nullTimeShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowDate(LocalDate.now().plusMonths(2), null));
    }

    @Test
    void invalidDateFormatShouldThrowException() {
        assertThrows(DateTimeParseException.class, () -> ShowDate.valueOf("30-08-2025", "15:00"));
    }

    @Test
    void invalidTimeFormatShouldThrowException() {
        String dateStr = LocalDate.now().plusDays(1).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        assertThrows(DateTimeParseException.class, () -> ShowDate.valueOf(dateStr, "25h00"));
    }

    @Test
    void pastDateTimeShouldThrowException() {
        LocalDate dateYesterday = LocalDate.now().minusDays(1);
        LocalTime time = LocalTime.of(20, 30);

        assertThrows(IllegalArgumentException.class, () -> new  ShowDate(dateYesterday, time));
    }

    @Test
    void testToStringAndTimeToStringAndDateToString() {
        String dateStr = LocalDate.now().plusDays(5).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        ShowDate date = ShowDate.valueOf(dateStr, "15:00");

        assertEquals(date.dateToString() + " " + date.timeToString(), date.toString());
    }

    @Test
    void equalShowDatesShouldBeEqual() {
        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(20, 30);

        ShowDate showDate1 = new ShowDate(date, time);
        ShowDate showDate2 = new ShowDate(date, time);

        assertEquals(showDate1, showDate2);
        assertEquals(showDate1.hashCode(), showDate2.hashCode());
    }

    @Test
    void unequalShowDatesShouldNotBeEqual() {
        LocalDate date = LocalDate.now().plusDays(1);

        ShowDate showDate1 = new ShowDate(date, LocalTime.of(20, 30));
        ShowDate showDate2 = new ShowDate(date, LocalTime.of(10, 30));

        assertNotEquals(showDate1, showDate2);
    }

    @Test
    void notEqualToOtherObjectType(){
        LocalDate date = LocalDate.now().plusDays(1);

        ShowDate showDate1 = new ShowDate(date, LocalTime.of(20, 30));

        assertNotEquals(showDate1, new Object());
    }

    @Test
    void testEqualsDifferentTime(){
        String dateStr = LocalDate.now().plusDays(5).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        ShowDate date = ShowDate.valueOf(dateStr, "15:00");
        ShowDate date2 = ShowDate.valueOf(dateStr, "20:00");

        assertNotEquals(date, date2);
    }

    @Test
    void testEqualsDifferentDate(){
        String dateStr = LocalDate.now().plusDays(5).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String dateStr2 = LocalDate.now().plusDays(10).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        ShowDate date = ShowDate.valueOf(dateStr, "15:00");
        ShowDate date2 = ShowDate.valueOf(dateStr2, "15:00");

        assertNotEquals(date, date2);
    }

    @Test
    void testEqualsWithNull(){
        String dateStr = LocalDate.now().plusDays(5).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        ShowDate date = ShowDate.valueOf(dateStr, "15:00");

        assertNotEquals(date, null);
    }
}
