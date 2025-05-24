package shodrone.showRequestManagement.domain;


import org.junit.jupiter.api.Test;
import shodrone.common.domain.Address;
import shodrone.common.domain.ShowPlace;

import static org.junit.jupiter.api.Assertions.*;

class ShowPlaceTest {

    @Test
    void validShowPlaceShouldCreateInstance(){
        Address address = Address.valueOf("123 Street");
        int height = 50;
        ShowPlace showPlace = new ShowPlace(address, height);

        assertEquals(address, showPlace.getAddress());
        assertEquals(height, showPlace.getHeight());
    }

    @Test
    void nullAddressShouldThrowException(){
        assertThrows(IllegalArgumentException.class, () -> ShowPlace.valueOf(null, 50));
    }

    @Test
    void heightZeroShouldThrowException(){
        Address address = Address.valueOf("123 Street");
        assertThrows(IllegalArgumentException.class, () -> ShowPlace.valueOf(address, 0));
    }

    @Test
    void negativeHeightShouldThrowException(){
        Address address = Address.valueOf("123 Street");
        assertThrows(IllegalArgumentException.class, () -> ShowPlace.valueOf(address, -50));
    }

    @Test
    void testToStringReturnsExpectedFormat(){
        Address address = Address.valueOf("123 Street");
        int height = 50;
        ShowPlace showPlace = new ShowPlace(address, height);

        String expected = "ShowPlace(" + address.toString() + ", " + height + ")";

        assertEquals(expected, showPlace.toString());
    }

    @Test
    void equalShowPlaceShouldBeEqual(){
        Address address = Address.valueOf("123 Street");
        int height = 50;

        ShowPlace showPlace = new ShowPlace(address, height);
        ShowPlace showPlace2 = new ShowPlace(address, height);

        assertEquals(showPlace, showPlace2);
        assertEquals(showPlace.hashCode(), showPlace2.hashCode());
    }

    @Test
    void equalsShouldReturnTrueForSameReference(){
        Address address = Address.valueOf("123 Street");
        int height = 50;
        ShowPlace showPlace = new ShowPlace(address, height);

        assertEquals(showPlace, showPlace);
    }

    @Test
    void differentShowPlaceShouldNotBeEqual(){
        Address address = Address.valueOf("123 Street");
        int height = 50;
        ShowPlace showPlace = new ShowPlace(address, height);

        Address address2 = Address.valueOf("123 OtherStreet");
        int height2 = 40;
        ShowPlace showPlace2 = new ShowPlace(address2, height2);

        assertNotEquals(showPlace, showPlace2);
    }

    @Test
    void differentHeightShouldNotBeEqual(){
        Address address = Address.valueOf("123 Street");
        int height = 50;
        ShowPlace showPlace = new ShowPlace(address, height);

        int height2 = 40;
        ShowPlace showPlace2 = new ShowPlace(address, height2);

        assertNotEquals(showPlace, showPlace2);
    }

    @Test
    void notEqualToOtherObjectType(){
        Address address = Address.valueOf("123 Street");
        int height = 50;
        ShowPlace showPlace = new ShowPlace(address, height);

        assertNotEquals(new Object(), showPlace);
    }

    @Test
    void testEqualsWithNull(){
        Address address = Address.valueOf("123 Street");
        int height = 50;
        ShowPlace showPlace = new ShowPlace(address, height);

        assertNotEquals(showPlace, null);
    }
}
