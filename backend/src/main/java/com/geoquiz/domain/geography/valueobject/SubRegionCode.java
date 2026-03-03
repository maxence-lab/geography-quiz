package com.geoquiz.domain.geography.valueobject;

import java.util.Objects;

public record SubRegionCode(String value) {
    public SubRegionCode {
        Objects.requireNonNull(value, "SubRegionCode cannot be null");
        value = value.trim().toUpperCase();
        if (value.isBlank()) {
            throw new IllegalArgumentException("SubRegionCode cannot be blank");
        }
        if (value.length() < 2 || value.length() > 6) {
            throw new IllegalArgumentException("SubRegionCode must be between 2 and 6 characters, got: " + value);
        }
        if (!value.matches("[A-Z0-9-]+")) {
            throw new IllegalArgumentException("SubRegionCode must contain only letters, digits and hyphens, got: " + value);
        }
    }
}
