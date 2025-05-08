package shodrone.common.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressTest {

    @Test
    void validAddressShouldBeCreated() {
        Address address = Address.valueOf("Test address");
        assertEquals("Test address", address.toString());
    }

    @Test
    void nullAddressShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> Address.valueOf(null));
    }

    @Test
    void emptyAddressShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> Address.valueOf(""));
    }

    @Test
    void addressEqualityShouldWork() {
        Address a1 = Address.valueOf("Test address");
        Address a2 = Address.valueOf("Test address");

        assertEquals(a1, a2);
        assertEquals(a1.hashCode(), a2.hashCode());
    }

    @Test
    void addressInequalityShouldWork() {
        Address a1 = Address.valueOf("Test address1");
        Address a2 = Address.valueOf("Test address2");

        assertNotEquals(a1, a2);
    }

    @Test
    void equalsShouldReturnFalseForDifferentType() {
        Address address = Address.valueOf("Test address");
        assertNotEquals(address, new Object());
    }

    @Test
    void equalsShouldReturnTrueForSameReference() {
        Address address = Address.valueOf("Test address");
        assertEquals(address, address);
    }

    @Test
    void compareToShouldReturnZeroForEqualAddresses() {
        Address a1 = Address.valueOf("Test address");
        Address a2 = Address.valueOf("Test address");

        assertEquals(0, a1.compareTo(a2));
    }

    @Test
    void compareToShouldRespectLexicographicOrder() {
        Address a1 = Address.valueOf("A Street");
        Address a2 = Address.valueOf("B Street");

        assertTrue(a1.compareTo(a2) < 0);
        assertTrue(a2.compareTo(a1) > 0);
    }
}