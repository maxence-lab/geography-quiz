package com.geoquiz.domain.quiz.valueobject;

import java.util.Objects;

public record QuizConfig(QuizType type, QuizDifficulty difficulty, int questionCount) {
    public QuizConfig {
        Objects.requireNonNull(type, "QuizType cannot be null");
        Objects.requireNonNull(difficulty, "QuizDifficulty cannot be null");
        if (questionCount < 5 || questionCount > 50) {
            throw new IllegalArgumentException("questionCount must be between 5 and 50, got: " + questionCount);
        }
    }
}
