package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressTest {

    @Test
    @DisplayName("isPostalCodeValid: valid lowercase input")
    void testIsPostalCodeValid_lowercase() {
        String postalCode = "h3z2y7";
        boolean expResult = true;
        boolean result = Address.isPostalCodeValid(postalCode);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: valid uppercase input")
    void testIsPostalCodeValid_uppercase() {
        String postalCode = "A1B2C3";
        boolean expResult = true;
        boolean result = Address.isPostalCodeValid(postalCode);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: wrong length")
    void testIsPostalCodeValid_wrongLength() {
        String postalCode = "A1B2C";
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(postalCode);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: digit in letter position")
    void testIsPostalCodeValid_digitInLetterPosition() {
        String postalCode = "11B2C3";
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(postalCode);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: letter in digit position")
    void testIsPostalCodeValid_letterInDigitPosition() {
        String postalCode = "AAB2C3";
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(postalCode);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: null input")
    void testIsPostalCodeValid_null() {
        String postalCode = null;
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(postalCode);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("Address constructor: valid postal code uppercases value")
    void testConstructor_validAddress() {
        Address address = new Address(123, "Main St", "Montreal", Address.Province.QC, "h3z2y7");
        assertEquals(123, address.getStreetNo());
        assertEquals("Main St", address.getStreet());
        assertEquals("Montreal", address.getCity());
        assertEquals(Address.Province.QC, address.getProvince());
        assertEquals("H3Z2Y7", address.getPostalCode());
    }

    @Test
    @DisplayName("Address constructor: invalid postal code resets fields")
    void testConstructor_invalidPostalCode() {
        Address address = new Address(123, "Main St", "Montreal", Address.Province.QC, "invalid");
        assertEquals(-1, address.getStreetNo());
        assertNull(address.getStreet());
        assertNull(address.getCity());
        assertNull(address.getProvince());
        assertNull(address.getPostalCode());
    }
}