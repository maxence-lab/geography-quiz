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

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StartQuizUseCaseTest {

    private InMemoryCountryRepository countryRepository;
    private InMemoryQuizRepository quizRepository;
    private InMemoryQuizSessionRepository sessionRepository;
    private StartQuizUseCase useCase;

    @BeforeEach
    void setUp() {
        countryRepository = new InMemoryCountryRepository();
        quizRepository = new InMemoryQuizRepository();
        sessionRepository = new InMemoryQuizSessionRepository();
        useCase = new StartQuizUseCase(countryRepository, quizRepository, sessionRepository);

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
    }

    @Test
    void shouldReturnQuizAndSessionIds() {
        QuizStartedDto result = useCase.execute("CAPITALS", "EASY", 5);
        assertThat(result.quizId()).isNotBlank();
        assertThat(result.sessionId()).isNotBlank();
    }

    @Test
    void shouldPersistQuiz() {
        QuizStartedDto result = useCase.execute("CAPITALS", "EASY", 5);
        assertThat(quizRepository.findById(new com.geoquiz.domain.quiz.valueobject.QuizId(java.util.UUID.fromString(result.quizId())))).isPresent();
    }

    @Test
    void shouldCreateQuizWithCorrectQuestionCount() {
        QuizStartedDto result = useCase.execute("CAPITALS", "EASY", 5);
        var quiz = quizRepository.findById(new com.geoquiz.domain.quiz.valueobject.QuizId(java.util.UUID.fromString(result.quizId()))).get();
        assertThat(quiz.getQuestions()).hasSize(5);
    }

    @Test
    void shouldThrowWhenNotEnoughCountries() {
        assertThatThrownBy(() -> useCase.execute("CAPITALS", "EASY", 10))
                .isInstanceOf(IllegalStateException.class);
    }
}
