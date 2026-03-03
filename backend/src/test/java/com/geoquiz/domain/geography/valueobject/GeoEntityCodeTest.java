package com.geoquiz.domain.geography.valueobject;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GeoEntityCodeTest {
    @Test
    void should_accept_one_char_code() {
        var code = new GeoEntityCode("A");
        assertEquals("A", code.value());
    }

    @Test
    void should_accept_two_char_code() {
        var code = new GeoEntityCode("FR");
        assertEquals("FR", code.value());
    }

    @Test
    void should_accept_three_char_code() {
        var code = new GeoEntityCode("FRA");
        assertEquals("FRA", code.value());
    }

    @Test
    void should_normalize_to_uppercase() {
        assertEquals("FR", new GeoEntityCode("fr").value());
    }

    @Test
    void should_trim_whitespace() {
        assertEquals("US", new GeoEntityCode(" US ").value());
    }

    @Test
    void should_accept_alphanumeric_code() {
        var code = new GeoEntityCode("A1");
        assertEquals("A1", code.value());
    }


    @Test
    void should_reject_null() {
        assertThrows(NullPointerException.class, () -> new GeoEntityCode(null));
    }

    @Test
    void should_reject_blank() {
        assertThrows(IllegalArgumentException.class, () -> new GeoEntityCode(""));
        assertThrows(IllegalArgumentException.class, () -> new GeoEntityCode("   "));
    }

    @Test
    void should_reject_code_exceeding_three_chars() {
        assertThrows(IllegalArgumentException.class, () -> new GeoEntityCode("ABCD"));
    }

    @Test
    void should_reject_special_characters() {
        assertThrows(IllegalArgumentException.class, () -> new GeoEntityCode("F-R"));
        assertThrows(IllegalArgumentException.class, () -> new GeoEntityCode("F R"));
    }
}
