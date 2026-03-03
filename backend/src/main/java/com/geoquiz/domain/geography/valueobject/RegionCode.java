package com.geoquiz.domain.geography.valueobject;

import java.util.Objects;

public record RegionCode(String value) {
    public RegionCode {
        Objects.requireNonNull(value, "RegionCode cannot be null");
        value = value.trim().toUpperCase();
        if (value.isBlank()) {
            throw new IllegalArgumentException("RegionCode cannot be blank");
        }
        if (value.length() < 2 || value.length() > 4) {
            throw new IllegalArgumentException("RegionCode must be between 2 and 4 characters, got: " + value);
        }
        if (!value.matches("[A-Z0-9]+")) {
            throw new IllegalArgumentException("RegionCode must contain only letters and digits, got: " + value);
        }
    }
}
