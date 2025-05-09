package shodrone.userManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordHasherTest {
    private final PasswordHasher hasher = new PasswordHasher();

    @Test
    void encodeShouldReturnNonNullHash() {
        String rawPassword = "MySecurePass123";
        String encoded = hasher.encode(rawPassword);

        assertNotNull(encoded);
        assertNotEquals(rawPassword, encoded);
    }

    @Test
    void encodeShouldProduceDifferentHashesForSamePassword() {
        String password = "MySecurePass123";
        String encoded1 = hasher.encode(password);
        String encoded2 = hasher.encode(password);

        assertNotEquals(encoded1, encoded2);
    }

    @Test
    void encodeShouldThrowIllegalArgumentExceptionWhenNull() {
        assertThrows(IllegalArgumentException.class, () -> hasher.encode(null));
    }


    @Test
    void matchesShouldReturnTrueForValidMatch() {
        String rawPassword = "MySecurePass123";
        String encoded = hasher.encode(rawPassword);

        assertTrue(hasher.matches(rawPassword, encoded));
    }

    @Test
    void matchesShouldReturnFalseForWrongPassword() {
        String rawPassword = "RightPassword";
        String wrongPassword = "WrongPassword";
        String encoded = hasher.encode(rawPassword);

        assertFalse(hasher.matches(wrongPassword, encoded));
    }

    @Test
    void matchesShouldReturnFalseWhenEncodedPasswordIsNull() {
        assertFalse(hasher.matches("validPassword", null));
    }

    @Test
    void matchesShouldThrowIllegalArgumentExceptionWhenRawPasswordIsNull() {
        String encoded = hasher.encode("validPassword");
        assertThrows(IllegalArgumentException.class, () -> hasher.matches(null, encoded));
    }

    @Test
    void matchesShouldThrowIllegalArgumentExceptionWhenBothAreNull() {
        assertThrows(IllegalArgumentException.class, () -> hasher.matches(null, null));
    }
}