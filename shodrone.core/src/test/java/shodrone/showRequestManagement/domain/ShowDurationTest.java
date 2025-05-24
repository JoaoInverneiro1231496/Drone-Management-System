package shodrone.showRequestManagement.domain;

import org.junit.jupiter.api.Test;
import shodrone.common.domain.ShowDuration;

import static org.junit.jupiter.api.Assertions.*;

class ShowDurationTest {

    @Test
    void validDurationShouldCreateInstance(){
        ShowDuration duration = ShowDuration.valueOf(30);

        assertEquals("30 minutes", duration.toString());
    }

    @Test
    void minimumValidDurationShouldCreateInstance(){
        ShowDuration duration = ShowDuration.valueOf(1);

        assertEquals("1 minutes", duration.toString());
    }

    @Test
    void maximumValidDurationShouldCreateInstance(){
        ShowDuration duration = ShowDuration.valueOf(59);

        assertEquals("59 minutes", duration.toString());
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
    void durationGreaterThan59ShouldThrowException(){
        assertThrows(IllegalArgumentException.class, () -> ShowDuration.valueOf(60));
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
}
