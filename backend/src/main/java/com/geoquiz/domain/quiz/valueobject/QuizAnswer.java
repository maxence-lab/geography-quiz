package com.geoquiz.domain.quiz.valueobject;

import java.util.Objects;

public record QuizAnswer(String value) {
    public QuizAnswer {
        Objects.requireNonNull(value, "QuizAnswer cannot be null");
        value = value.trim().toLowerCase();
        if (value.isBlank()) {
            throw new IllegalArgumentException("QuizAnswer cannot be blank");
        }
    }
}
