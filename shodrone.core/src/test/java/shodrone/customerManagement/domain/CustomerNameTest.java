package shodrone.customerManagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerNameTest {

    @Test
    void validNameShouldCreateInstance() {
        CustomerName name = CustomerName.valueOf("Customer Name");
        assertEquals("Customer Name", name.toString());
    }

    @Test
    void emptyNameShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> CustomerName.valueOf(""));
    }

    @Test
    void nullNameShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> CustomerName.valueOf(null));
    }

    @Test
    void equalNamesShouldBeEqual() {
        CustomerName name1 = CustomerName.valueOf("Customer Name");
        CustomerName name2 = CustomerName.valueOf("Customer Name");
        assertEquals(name1, name2);
        assertEquals(name1.hashCode(), name2.hashCode());
    }

    @Test
    void equalsShouldReturnTrueForSameReference() {
        CustomerName name = CustomerName.valueOf("Customer Name");
        assertEquals(name, name);
    }

    @Test
    void differentNamesShouldNotBeEqual() {
        CustomerName name1 = CustomerName.valueOf("Customer Name1");
        CustomerName name2 = CustomerName.valueOf("Customer Name2");
        assertNotEquals(name1, name2);
    }

    @Test
    void notEqualToOtherObjectType() {
        CustomerName name = CustomerName.valueOf("Customer Name");
        assertNotEquals(name, new Object());
    }
}