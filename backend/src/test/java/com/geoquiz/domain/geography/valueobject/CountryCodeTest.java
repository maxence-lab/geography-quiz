package com.geoquiz.domain.geography.valueobject;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CountryCodeTest {
    @Test
    void should_normalize_to_uppercase() {
        assertEquals("FR", new CountryCode("fr").value());
    }

    @Test
    void should_trim_whitespace() {
        assertEquals("US", new CountryCode(" US ").value());
    }

    @Test
    void should_reject_null() {
        assertThrows(NullPointerException.class, () -> new CountryCode(null));
    }

    @Test
    void should_reject_blank() {
        assertThrows(IllegalArgumentException.class, () -> new CountryCode(""));
        assertThrows(IllegalArgumentException.class, () -> new CountryCode("   "));
    }

    @Test
    void should_reject_single_char() {
        assertThrows(IllegalArgumentException.class, () -> new CountryCode("F"));
    }

    @Test
    void should_reject_three_chars() {
        assertThrows(IllegalArgumentException.class, () -> new CountryCode("FRA"));
    }

    @Test
    void should_reject_digits() {
        assertThrows(IllegalArgumentException.class, () -> new CountryCode("F1"));
    }

}
