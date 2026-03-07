package com.geoquiz.infrastructure.persistence.inmemory;

import com.geoquiz.domain.quiz.model.QuizSession;
import com.geoquiz.domain.quiz.valueobject.QuizId;
import com.geoquiz.domain.quiz.valueobject.QuizSessionId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class InMemoryQuizSessionRepositoryTest {

    private InMemoryQuizSessionRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryQuizSessionRepository();
    }

    private QuizSession newSession() {
        return new QuizSession(QuizSessionId.generate(), QuizId.generate());
    }

    @Test
    void shouldReturnEmptyWhenNotFound() {
        assertThat(repository.findById(QuizSessionId.generate())).isEmpty();
    }

    @Test
    void shouldSaveAndFindById() {
        QuizSession session = newSession();
        repository.save(session);
        assertThat(repository.findById(session.getId())).isPresent();
    }
}
