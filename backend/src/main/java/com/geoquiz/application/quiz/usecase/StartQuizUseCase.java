package com.geoquiz.application.quiz.usecase;

import com.geoquiz.application.quiz.dto.QuizStartedDto;
import com.geoquiz.domain.geography.model.Country;
import com.geoquiz.domain.geography.repository.CountryRepository;
import com.geoquiz.domain.quiz.model.Quiz;
import com.geoquiz.domain.quiz.model.QuizQuestion;
import com.geoquiz.domain.quiz.model.QuizSession;
import com.geoquiz.domain.quiz.repository.QuizRepository;
import com.geoquiz.domain.quiz.repository.QuizSessionRepository;
import com.geoquiz.domain.quiz.valueobject.QuizConfig;
import com.geoquiz.domain.quiz.valueobject.QuizDifficulty;
import com.geoquiz.domain.quiz.valueobject.QuizId;
import com.geoquiz.domain.quiz.valueobject.QuizQuestionId;
import com.geoquiz.domain.quiz.valueobject.QuizSessionId;
import com.geoquiz.domain.quiz.valueobject.QuizType;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class StartQuizUseCase {

    private final CountryRepository countryRepository;
    private final QuizRepository quizRepository;
    private final QuizSessionRepository quizSessionRepository;

    public StartQuizUseCase(CountryRepository countryRepository,
                            QuizRepository quizRepository,
                            QuizSessionRepository quizSessionRepository) {
        this.countryRepository = countryRepository;
        this.quizRepository = quizRepository;
        this.quizSessionRepository = quizSessionRepository;
    }

    public QuizStartedDto execute(String type, String difficulty, int questionCount) {
        QuizConfig config = new QuizConfig(
                QuizType.valueOf(type.toUpperCase()),
                QuizDifficulty.valueOf(difficulty.toUpperCase()),
                questionCount
        );

        List<Country> allCountries = countryRepository.findAll();
        if (allCountries.size() < questionCount) {
            throw new IllegalStateException(
                    "Not enough countries in repository: need " + questionCount + ", got " + allCountries.size());
        }

        List<Country> shuffled = new ArrayList<>(allCountries);
        Collections.shuffle(shuffled);
        List<Country> selected = shuffled.subList(0, questionCount);

        List<QuizQuestion> questions = selected.stream()
                .map(country -> buildQuestion(country, shuffled, config.type()))
                .toList();

        Quiz quiz = new Quiz(QuizId.generate(), config, questions);
        QuizSession session = new QuizSession(QuizSessionId.generate(), quiz.getId());

        quizRepository.save(quiz);
        quizSessionRepository.save(session);

        return new QuizStartedDto(
                quiz.getId().value().toString(),
                session.getId().value().toString()
        );
    }

    private QuizQuestion buildQuestion(Country country, List<Country> allCountries, QuizType type) {
        String correctAnswer = switch (type) {
            case CAPITALS -> country.getCapital().cityName().value();
            default -> throw new UnsupportedOperationException("Quiz type not yet supported: " + type);
        };

        List<String> distractorPool = allCountries.stream()
                .filter(c -> !c.getCode().equals(country.getCode()))
                .map(c -> switch (type) {
                    case CAPITALS -> c.getCapital().cityName().value();
                    default -> throw new UnsupportedOperationException("Quiz type not yet supported: " + type);
                })
                .toList();

        List<String> distractors = new ArrayList<>(distractorPool);
        Collections.shuffle(distractors);
        distractors = distractors.stream().limit(3).toList();

        return new QuizQuestion(
                QuizQuestionId.generate(),
                country.getCode(),
                type,
                correctAnswer,
                distractors
        );
    }
}
