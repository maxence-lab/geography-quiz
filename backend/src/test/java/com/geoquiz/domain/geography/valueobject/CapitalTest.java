package com.geoquiz.domain.geography.valueobject;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CapitalTest {
    @Test
    void should_store_city_name() {
        var name = new GeoName("Paris");
        assertEquals(name, new Capital(name).cityName());
    }

    @Test
    void should_reject_null() {
        assertThrows(NullPointerException.class, () -> new Capital(null));
    }
}
