package shodrone.showRequestManagement.domain;

import org.junit.jupiter.api.Test;

import java.text.SimpleDateFormat;
import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.*;

class ShowRequestHistoryTest {

    @Test
    void validConstructorShouldSetFields() {
        Calendar date = Calendar.getInstance();
        ShowRequestHistory showRequestHistory = new ShowRequestHistory("Initial request", date);

        assertEquals("Initial request", showRequestHistory.getDescription());
        assertEquals(date, showRequestHistory.getDate());
    }

    @Test
    void nullDateShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new ShowRequestHistory("Description", null));
    }

    @Test
    void emptyDescriptionShouldThrowException() {
        Calendar date = Calendar.getInstance();

        assertThrows(IllegalArgumentException.class, () -> new ShowRequestHistory("", date));
    }

    @Test
    void factoryMethodCreatedShouldReturnValidObject() {
        ShowRequestHistory history = ShowRequestHistory.created();

        assertNotNull(history.getDescription());
        assertTrue(!history.getDescription().isEmpty());
        assertNotNull(history.getDate());
    }

    @Test
    void factoryMethodEditedShouldIncludeDetails() {
        ShowRequestHistory history = ShowRequestHistory.edited("Edited");

        assertTrue(history.getDescription().contains("Edited"));
        assertNotNull(history.getDate());
    }

    @Test
    void formattedDateShouldReturnCorrectFormat(){
        Calendar date = Calendar.getInstance();
        date.set(2025, Calendar.NOVEMBER, 25);
        ShowRequestHistory showRequestHistory = new ShowRequestHistory("History", date);

        assertEquals("25/11/2025", showRequestHistory.formattedDate());
    }

    @Test
    void toStringShouldReturnCorrectString(){
        Calendar date = Calendar.getInstance();
        date.set(2025, Calendar.NOVEMBER, 25);
        ShowRequestHistory showRequestHistory = new ShowRequestHistory("History", date);

        String expectedDate = new SimpleDateFormat("dd/MM/yyyy").format(date.getTime());
        assertTrue(showRequestHistory.toString().contains(expectedDate));
        assertTrue(showRequestHistory.toString().contains("History"));
    }

    @Test
    void equalObjectsShouldBeEqual() {
        Calendar date = Calendar.getInstance();
        ShowRequestHistory showRequestHistory = new ShowRequestHistory("History", date);
        ShowRequestHistory showRequestHistory2 = new ShowRequestHistory("History", date);

        assertEquals(showRequestHistory, showRequestHistory2);
        assertEquals(showRequestHistory.hashCode(), showRequestHistory2.hashCode());
    }

    @Test
    void unequalObjectsShouldNotBeEqual() {
        Calendar date = Calendar.getInstance();
        Calendar date2 = (Calendar) date.clone();
        date2.add(Calendar.DATE, 1);

        ShowRequestHistory showRequestHistory = new ShowRequestHistory("History", date);
        ShowRequestHistory showRequestHistory2 = new ShowRequestHistory("History", date2);

        assertNotEquals(showRequestHistory, showRequestHistory2);
    }
}
