package com.geoquiz.domain.geography.valueobject;

import java.util.Objects;

public record GeoEntityCode(String value) {
    public GeoEntityCode {
        Objects.requireNonNull(value, "GeoEntityCode cannot be null");
        value = value.trim().toUpperCase();
        if (value.isBlank()) {
            throw new IllegalArgumentException("GeoEntityCode cannot be blank");
        }
        if (value.length() > 3) {
            throw new IllegalArgumentException("GeoEntityCode cannot exceed 3 characters, got: " + value);
        }
        if (!value.matches("[A-Z0-9]+")) {
            throw new IllegalArgumentException("GeoEntityCode must contain only letters and digits, got: " + value);
        }
    }
}
