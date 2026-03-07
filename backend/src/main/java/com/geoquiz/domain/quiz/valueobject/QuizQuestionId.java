package com.geoquiz.domain.quiz.valueobject;

import java.util.Objects;
import java.util.UUID;

public record QuizQuestionId(UUID value) {
    public QuizQuestionId {
        Objects.requireNonNull(value, "QuizQuestionId cannot be null");
    }

    public static QuizQuestionId generate() {
        return new QuizQuestionId(UUID.randomUUID());
    }
}
