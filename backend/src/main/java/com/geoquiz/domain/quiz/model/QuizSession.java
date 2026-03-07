package com.geoquiz.domain.quiz.model;

import com.geoquiz.domain.quiz.valueobject.QuizId;
import com.geoquiz.domain.quiz.valueobject.QuizSessionId;

import java.time.Instant;
import java.util.Objects;

public class QuizSession {

    private final QuizSessionId id;
    private final QuizId quizId;
    private final Instant startedAt;
    private Instant completedAt;

    public QuizSession(QuizSessionId id, QuizId quizId) {
        this.id = Objects.requireNonNull(id, "QuizSessionId cannot be null");
        this.quizId = Objects.requireNonNull(quizId, "QuizId cannot be null");
        this.startedAt = Instant.now();
        this.completedAt = null;
    }

    public void complete() {
        if (completedAt != null) throw new IllegalStateException("Session already completed");
        this.completedAt = Instant.now();
    }

    public boolean isCompleted() {
        return completedAt != null;
    }

    public QuizSessionId getId() { return id; }
    public QuizId getQuizId() { return quizId; }
    public Instant getStartedAt() { return startedAt; }
    public Instant getCompletedAt() { return completedAt; }
}
