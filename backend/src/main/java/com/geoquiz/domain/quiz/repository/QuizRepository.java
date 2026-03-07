package com.geoquiz.domain.quiz.repository;

import com.geoquiz.domain.quiz.model.Quiz;
import com.geoquiz.domain.quiz.valueobject.QuizId;

import java.util.Optional;

public interface QuizRepository {
    Optional<Quiz> findById(QuizId id);
    void save(Quiz quiz);
}
