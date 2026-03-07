package com.geoquiz.infrastructure.persistence.inmemory;

import com.geoquiz.domain.quiz.model.Quiz;
import com.geoquiz.domain.quiz.repository.QuizRepository;
import com.geoquiz.domain.quiz.valueobject.QuizId;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryQuizRepository implements QuizRepository {

    private final Map<QuizId, Quiz> store = new HashMap<>();

    @Override
    public Optional<Quiz> findById(QuizId id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void save(Quiz quiz) {
        store.put(quiz.getId(), quiz);
    }
}
