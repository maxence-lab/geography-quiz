package com.geoquiz.infrastructure.persistence.inmemory;

import com.geoquiz.domain.quiz.model.Quiz;
import com.geoquiz.domain.quiz.valueobject.QuizConfig;
import com.geoquiz.domain.quiz.valueobject.QuizDifficulty;
import com.geoquiz.domain.quiz.valueobject.QuizId;
import com.geoquiz.domain.quiz.valueobject.QuizType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class InMemoryQuizRepositoryTest {

    private InMemoryQuizRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryQuizRepository();
    }

    private Quiz newQuiz() {
        return new Quiz(QuizId.generate(), new QuizConfig(QuizType.CAPITALS, QuizDifficulty.EASY, 5), List.of());
    }

    @Test
    void shouldReturnEmptyWhenNotFound() {
        assertThat(repository.findById(QuizId.generate())).isEmpty();
    }

    @Test
    void shouldSaveAndFindById() {
        Quiz quiz = newQuiz();
        repository.save(quiz);
        assertThat(repository.findById(quiz.getId())).isPresent();
    }

    @Test
    void shouldOverwriteOnSaveWithSameId() {
        Quiz quiz = newQuiz();
        repository.save(quiz);
        repository.save(quiz);
        assertThat(repository.findById(quiz.getId())).isPresent();
    }
}
