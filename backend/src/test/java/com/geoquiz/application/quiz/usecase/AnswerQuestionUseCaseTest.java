package com.geoquiz.application.quiz.usecase;

import com.geoquiz.application.quiz.dto.QuizStartedDto;
import com.geoquiz.domain.geography.model.Country;
import com.geoquiz.domain.geography.valueobject.Capital;
import com.geoquiz.domain.geography.valueobject.Continent;
import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.geography.valueobject.GeoName;
import com.geoquiz.infrastructure.persistence.inmemory.InMemoryCountryRepository;
import com.geoquiz.infrastructure.persistence.inmemory.InMemoryQuizRepository;
import com.geoquiz.infrastructure.persistence.inmemory.InMemoryQuizSessionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AnswerQuestionUseCaseTest {

    private InMemoryQuizRepository quizRepository;
    private StartQuizUseCase startQuizUseCase;
    private AnswerQuestionUseCase answerUseCase;

    @BeforeEach
    void setUp() {
        InMemoryCountryRepository countryRepository = new InMemoryCountryRepository();
        quizRepository = new InMemoryQuizRepository();
        InMemoryQuizSessionRepository sessionRepository = new InMemoryQuizSessionRepository();

        for (String[] c : new String[][]{
                {"FR", "France", "Paris"},
                {"DE", "Germany", "Berlin"},
                {"JP", "Japan", "Tokyo"},
                {"BR", "Brazil", "Brasilia"},
                {"AU", "Australia", "Canberra"}
        }) {
            countryRepository.save(new Country(
                    new CountryCode(c[0]), new GeoName(c[1]),
                    new Capital(new GeoName(c[2])), Continent.EUROPE));
        }

        startQuizUseCase = new StartQuizUseCase(countryRepository, quizRepository, sessionRepository);
        answerUseCase = new AnswerQuestionUseCase(quizRepository);
    }

    @Test
    void shouldAnswerQuestion() {
        QuizStartedDto started = startQuizUseCase.execute("CAPITALS", "EASY", 5);
        var quiz = quizRepository.findById(new com.geoquiz.domain.quiz.valueobject.QuizId(java.util.UUID.fromString(started.quizId()))).get();
        String questionId = quiz.getQuestions().get(0).getId().value().toString();
        String correctAnswer = quiz.getQuestions().get(0).getCorrectAnswer();

        boolean result = answerUseCase.execute(started.quizId(), questionId, correctAnswer);

        assertThat(quiz.getQuestions().get(0).isAnswered()).isTrue();
        assertThat(result).isTrue();
    }

    @Test
    void shouldThrowWhenQuizNotFound() {
        assertThatThrownBy(() -> answerUseCase.execute(UUID.randomUUID().toString(), UUID.randomUUID().toString(), "Paris"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
