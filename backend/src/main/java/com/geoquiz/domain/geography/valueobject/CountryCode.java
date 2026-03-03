package com.geoquiz.domain.geography.valueobject;

import java.util.Objects;

public record CountryCode(String value) {
    public CountryCode {
        Objects.requireNonNull(value, "CountryCode cannot be null");
        value = value.trim().toUpperCase();
        if (value.isBlank()) {
            throw new IllegalArgumentException("CountryCode cannot be blank");
        }
        if (value.length() != 2) {
            throw new IllegalArgumentException("CountryCode must be exactly 2 characters, got: " + value);
        }
        if (!value.matches("[A-Z]{2}")) {
            throw new IllegalArgumentException("CountryCode must contain only letters, got: " + value);
        }
    }
}
