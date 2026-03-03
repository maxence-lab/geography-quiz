package com.geoquiz.domain.geography.valueobject;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GeoNameTest {
    @Test
    void should_trim_whitespace() {
        assertEquals("France", new GeoName(" France ").value());
    }

    @Test
    void should_preserve_original_case() {
        assertEquals("Île-de-France", new GeoName("Île-de-France").value());
    }

    @Test
    void should_accept_unicode() {
        assertEquals("日本", new GeoName("日本").value());
    }

    @Test
    void should_accept_single_char() {
        assertEquals("A", new GeoName("A").value());
    }

    @Test
    void should_accept_hundred_chars() {
        String hundredChars = "A".repeat(100);
        assertEquals(hundredChars, new GeoName(hundredChars).value());
    }

    @Test
    void should_reject_null() {
        assertThrows(NullPointerException.class, () -> new GeoName(null));
    }

    @Test
    void should_reject_blank() {
        assertThrows(IllegalArgumentException.class, () -> new GeoName(""));
        assertThrows(IllegalArgumentException.class, () -> new GeoName("   "));
    }

    @Test
    void should_reject_over_hundred_chars() {
        assertThrows(IllegalArgumentException.class, () -> new GeoName("A".repeat(101)));
    }
}
