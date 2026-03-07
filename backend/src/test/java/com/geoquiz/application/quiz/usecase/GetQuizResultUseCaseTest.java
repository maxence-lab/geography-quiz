package com.geoquiz.application.quiz.usecase;

import com.geoquiz.application.quiz.dto.QuizStartedDto;
import com.geoquiz.application.quiz.dto.ScoreDto;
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

class GetQuizResultUseCaseTest {

    private InMemoryQuizRepository quizRepository;
    private StartQuizUseCase startQuizUseCase;
    private AnswerQuestionUseCase answerUseCase;
    private GetQuizResultUseCase resultUseCase;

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
        resultUseCase = new GetQuizResultUseCase(quizRepository);
    }

    @Test
    void shouldReturnScoreAfterAllAnswered() {
        QuizStartedDto started = startQuizUseCase.execute("CAPITALS", "EASY", 5);
        var quiz = quizRepository.findById(new com.geoquiz.domain.quiz.valueobject.QuizId(java.util.UUID.fromString(started.quizId()))).get();

        quiz.getQuestions().forEach(q ->
                answerUseCase.execute(started.quizId(), q.getId().value().toString(), q.getCorrectAnswer())
        );

        ScoreDto score = resultUseCase.execute(started.quizId());
        assertThat(score.correct()).isEqualTo(5);
        assertThat(score.total()).isEqualTo(5);
        assertThat(score.perfect()).isTrue();
    }

    @Test
    void shouldThrowWhenQuizNotFound() {
        assertThatThrownBy(() -> resultUseCase.execute(UUID.randomUUID().toString()))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
