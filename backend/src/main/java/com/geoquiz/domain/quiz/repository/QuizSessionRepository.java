package com.geoquiz.domain.quiz.repository;

import com.geoquiz.domain.quiz.model.QuizSession;
import com.geoquiz.domain.quiz.valueobject.QuizSessionId;

import java.util.Optional;

public interface QuizSessionRepository {
    Optional<QuizSession> findById(QuizSessionId id);
    void save(QuizSession session);
}
