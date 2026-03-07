package com.geoquiz.infrastructure.persistence.inmemory;

import com.geoquiz.domain.quiz.model.QuizSession;
import com.geoquiz.domain.quiz.repository.QuizSessionRepository;
import com.geoquiz.domain.quiz.valueobject.QuizSessionId;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryQuizSessionRepository implements QuizSessionRepository {

    private final Map<QuizSessionId, QuizSession> store = new HashMap<>();

    @Override
    public Optional<QuizSession> findById(QuizSessionId id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void save(QuizSession session) {
        store.put(session.getId(), session);
    }
}
