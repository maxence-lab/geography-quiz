package com.geoquiz.domain.geography.valueobject;

import java.util.Objects;

public record Capital(GeoName cityName) {
    public Capital {
        Objects.requireNonNull(cityName, "Capital city name cannot be null");
    }
}
