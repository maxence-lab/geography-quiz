package com.geoquiz.domain.geography.valueobject;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SubRegionCodeTest {

    @Test
    void should_normalize_to_uppercase() {
        assertEquals("FR-IDF", new SubRegionCode("fr-idf").value());
    }

    @Test
    void should_trim_whitespace() {
        assertEquals("US-CA", new SubRegionCode(" US-CA ").value());
    }

    @Test
    void should_accept_two_char_code() {
        assertEquals("DE", new SubRegionCode("DE").value());
    }

    @Test
    void should_accept_six_char_code() {
        assertEquals("FR-IDF", new SubRegionCode("FR-IDF").value());
    }

    @Test
    void should_reject_null() {
        assertThrows(NullPointerException.class, () -> new SubRegionCode(null));
    }

    @Test
    void should_reject_blank() {
        assertThrows(IllegalArgumentException.class, () -> new SubRegionCode(""));
        assertThrows(IllegalArgumentException.class, () -> new SubRegionCode("   "));
    }

    @Test
    void should_reject_single_char() {
        assertThrows(IllegalArgumentException.class, () -> new SubRegionCode("A"));
    }

    @Test
    void should_reject_seven_chars() {
        assertThrows(IllegalArgumentException.class, () -> new SubRegionCode("FR-IDFF"));
    }

    @Test
    void should_reject_invalid_characters() {
        assertThrows(IllegalArgumentException.class, () -> new SubRegionCode("FR_IDF"));
        assertThrows(IllegalArgumentException.class, () -> new SubRegionCode("FR IDF"));
    }
}
