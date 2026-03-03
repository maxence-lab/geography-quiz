package com.geoquiz.domain.geography.valueobject;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RegionCodeTest {
    @Test
    void should_normalize_to_uppercase() {
        assertEquals("GP", new RegionCode("gp").value());
    }

    @Test
    void should_trim_whitespace() {
        assertEquals("HK", new RegionCode(" HK ").value());
    }

    @Test
    void should_accept_alphanumeric_code() {
        assertEquals("A1B2", new RegionCode("A1B2").value());
    }

    @Test
    void should_reject_null() {
        assertThrows(NullPointerException.class, () -> new RegionCode(null));
    }

    @Test
    void should_reject_blank() {
        assertThrows(IllegalArgumentException.class, () -> new RegionCode(""));
        assertThrows(IllegalArgumentException.class, () -> new RegionCode("   "));
    }

    @Test
    void should_reject_single_char() {
        assertThrows(IllegalArgumentException.class, () -> new RegionCode("A"));
    }

    @Test
    void should_reject_five_chars() {
        assertThrows(IllegalArgumentException.class, () -> new RegionCode("ABCDE"));
    }

    @Test
    void should_reject_special_characters() {
        assertThrows(IllegalArgumentException.class, () -> new RegionCode("A-B"));
        assertThrows(IllegalArgumentException.class, () -> new RegionCode("A B"));
    }
}
