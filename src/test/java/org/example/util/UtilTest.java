package org.example.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UtilTest {

    @Test
    @DisplayName("toTitleCase: lowercase words")
    void testToTitleCase_lowercaseWords() {
        String input = "computer science";
        String expResult = "Computer Science";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("toTitleCase: uppercase words")
    void testToTitleCase_uppercaseWords() {
        String input = "SOFTWARE ENGINEERING";
        String expResult = "Software Engineering";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("toTitleCase: mixed case single word")
    void testToTitleCase_mixedCaseSingleWord() {
        String input = "mOnTrEaL";
        String expResult = "Montreal";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("toTitleCase: single character")
    void testToTitleCase_singleCharacter() {
        String input = "a";
        String expResult = "A";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("toTitleCase: empty string")
    void testToTitleCase_emptyString() {
        String input = "";
        String expResult = "";
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("toTitleCase: null input")
    void testToTitleCase_null() {
        String input = null;
        String expResult = null;
        String result = Util.toTitleCase(input);
        assertEquals(expResult, result);
    }
}