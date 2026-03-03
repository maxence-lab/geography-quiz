package com.geoquiz.domain.geography.valueobject;

import java.util.Objects;

public record GeoName(String value) {
    public GeoName {
        Objects.requireNonNull(value, "GeoName cannot be null");
        value = value.trim();
        if (value.isBlank()) {
            throw new IllegalArgumentException("GeoName cannot be blank");
        }
        if (value.length() > 100) {
            throw new IllegalArgumentException("GeoName cannot exceed 100 characters, got: " + value.length());
        }
    }
}
