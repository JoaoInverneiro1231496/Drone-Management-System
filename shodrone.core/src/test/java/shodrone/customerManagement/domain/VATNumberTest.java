package shodrone.customerManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VATNumberTest {

    @Test
    void validVATNumberShouldBeCreated() {
        VATNumber vat = VATNumber.valueOf("PT123456789");
        assertEquals("PT123456789", vat.toString());
    }

    @Test
    void nullVATNumberShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            VATNumber.valueOf(null);
        });
    }

    @Test
    void emptyVATNumberShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            VATNumber.valueOf("");
        });
    }

    @Test
    void invalidVATNumberShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            VATNumber.valueOf("123456"); // Missing country code
        });
    }

    @Test
    void lowercaseVATShouldBecomeUppercase() {
        VATNumber vat = VATNumber.valueOf("pt123456789");
        assertEquals("PT123456789", vat.toString());
    }

    @Test
    void equalsShouldReturnTrueForSameValue() {
        VATNumber vat1 = VATNumber.valueOf("DE987654321");
        VATNumber vat2 = VATNumber.valueOf("DE987654321");
        assertEquals(vat1, vat2);
        assertEquals(vat1.hashCode(), vat1.hashCode());
    }

    @Test
    void equalsShouldReturnTrueForSameValueDifferentCase() {
        VATNumber vat1 = VATNumber.valueOf("DE987654321");
        VATNumber vat2 = VATNumber.valueOf("de987654321");
        assertEquals(vat1, vat2);
        assertEquals(vat1.hashCode(), vat1.hashCode());
    }

    @Test
    void equalsShouldReturnTrueForSameReference() {
        VATNumber vat = VATNumber.valueOf("DE987654321");
        assertEquals(vat, vat);
    }

    @Test
    void equalsShouldReturnFalseForDifferentValue() {
        VATNumber vat1 = VATNumber.valueOf("DE987654321");
        VATNumber vat2 = VATNumber.valueOf("DE123456789");
        assertNotEquals(vat1, vat2);
    }

    @Test
    void equalsShouldReturnFalseForDifferentType() {
        VATNumber vat = VATNumber.valueOf("DE987654321");
        assertNotEquals(vat, new Object());
    }

    @Test
    void compareToShouldReturnZeroForEqualValue() {
        VATNumber vat1 = VATNumber.valueOf("DE987654321");
        VATNumber vat2 = VATNumber.valueOf("DE987654321");

        assertEquals(0, vat1.compareTo(vat2));
    }

    @Test
    void compareToShouldRespectLexicographicOrder() {
        VATNumber vat1 = VATNumber.valueOf("AT111111111");
        VATNumber vat2 = VATNumber.valueOf("BE222222222");

        assertTrue(vat1.compareTo(vat2) < 0);
        assertTrue(vat2.compareTo(vat1) > 0);
    }
}
