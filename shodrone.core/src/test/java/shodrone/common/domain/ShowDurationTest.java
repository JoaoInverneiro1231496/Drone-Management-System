package shodrone.common.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShowDurationTest {

    @Test
    void validDurationShouldCreateInstance(){
        ShowDuration duration = ShowDuration.valueOf(30);

        assertEquals(30, duration.value());
    }

    @Test
    void minimumValidDurationShouldCreateInstance(){
        ShowDuration duration = ShowDuration.valueOf(1);

        assertEquals(1, duration.value());
    }

    @Test
    void zeroDurationShouldThrowException(){
        assertThrows(IllegalArgumentException.class, () -> ShowDuration.valueOf(0));
    }

    @Test
    void negativeDurationShouldThrowException(){
        assertThrows(IllegalArgumentException.class, () -> ShowDuration.valueOf(-1));
    }

    @Test
    void equalDurationsShouldBeEqual(){
        ShowDuration duration = ShowDuration.valueOf(30);
        ShowDuration duration2 = ShowDuration.valueOf(30);

        assertEquals(duration, duration2);
        assertEquals(duration.hashCode(), duration2.hashCode());
    }

    @Test
    void equalsShouldReturnTrueForSameReference(){
        ShowDuration duration = ShowDuration.valueOf(30);

        assertEquals(duration, duration);
    }

    @Test
    void differentDurationsShouldNotBeEqual(){
        ShowDuration duration = ShowDuration.valueOf(30);
        ShowDuration duration2 = ShowDuration.valueOf(25);

        assertNotEquals(duration, duration2);
    }

    @Test
    void notEqualToOtherObjectType(){
        ShowDuration duration = ShowDuration.valueOf(30);

        assertNotEquals(duration, new Object());
    }

    @Test
    void toStringShouldReturnFormattedDuration() {
        ShowDuration duration = ShowDuration.valueOf(45);
        assertEquals("45 minutes", duration.toString());
    }

}
