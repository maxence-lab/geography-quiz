package com.geoquiz.domain.quiz.valueobject;

import java.util.Objects;
import java.util.UUID;

public record QuizId(UUID value) {
    public QuizId {
        Objects.requireNonNull(value, "QuizId cannot be null");
    }

    public static QuizId generate() {
        return new QuizId(UUID.randomUUID());
    }
}
