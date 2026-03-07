package com.geoquiz.domain.quiz.valueobject;

import java.util.Objects;
import java.util.UUID;

public record QuizSessionId(UUID value) {
    public QuizSessionId {
        Objects.requireNonNull(value, "QuizSessionId cannot be null");
    }

    public static QuizSessionId generate() {
        return new QuizSessionId(UUID.randomUUID());
    }
}
