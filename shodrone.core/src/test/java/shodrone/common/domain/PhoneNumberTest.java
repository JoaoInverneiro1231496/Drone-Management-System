package shodrone.common.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PhoneNumberTest {

    @Test
    void validPhoneNumberShouldBeCreatedAndNormalized() {
        String rawNumber = "+351 912-345-678";
        PhoneNumber phoneNumber = PhoneNumber.valueOf(rawNumber);

        assertEquals("+351912345678", phoneNumber.toString());
    }

    @Test
    void phoneNumberShouldBeEqualIfSameNumber() {
        PhoneNumber p1 = PhoneNumber.valueOf("+351912345678");
        PhoneNumber p2 = PhoneNumber.valueOf("+351 912 345 678");

        assertEquals(p1, p2);
        assertEquals(p1.hashCode(), p2.hashCode());
    }

    @Test
    void phoneNumberShouldNotBeEqualIfDifferentNumber() {
        PhoneNumber p1 = PhoneNumber.valueOf("+351912345678");
        PhoneNumber p2 = PhoneNumber.valueOf("+351912345679");

        assertNotEquals(p1, p2);
    }

    @Test
    void invalidPhoneNumberShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> PhoneNumber.valueOf("123456789"));
    }

    @Test
    void nullPhoneNumberShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> PhoneNumber.valueOf(null));
    }

    @Test
    void emptyPhoneNumberShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> PhoneNumber.valueOf(""));
    }

    @Test
    void phoneNumberToStringShouldReturnNormalizedNumber() {
        PhoneNumber phoneNumber = PhoneNumber.valueOf("+1 (800) 555-0199");
        assertEquals("+18005550199", phoneNumber.toString());
    }

    @Test
    void equalsShouldReturnFalseForDifferentType() {
        PhoneNumber phoneNumber = PhoneNumber.valueOf("+1234567890");
        assertNotEquals(phoneNumber, new Object());
    }

    @Test
    void equalsShouldReturnTrueForSameReference() {
        PhoneNumber phoneNumber = PhoneNumber.valueOf("+1234567890");
        assertEquals(phoneNumber, phoneNumber);
    }

}