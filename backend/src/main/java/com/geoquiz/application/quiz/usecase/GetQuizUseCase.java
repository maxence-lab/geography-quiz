package com.geoquiz.application.quiz.usecase;

import com.geoquiz.application.quiz.dto.QuizDto;
import com.geoquiz.application.quiz.dto.QuizQuestionDto;
import com.geoquiz.domain.geography.model.Country;
import com.geoquiz.domain.geography.repository.CountryRepository;
import com.geoquiz.domain.quiz.model.QuizQuestion;
import com.geoquiz.domain.quiz.repository.QuizRepository;
import com.geoquiz.domain.quiz.valueobject.QuizId;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
public class GetQuizUseCase {

    private final QuizRepository quizRepository;
    private final CountryRepository countryRepository;

    public GetQuizUseCase(QuizRepository quizRepository, CountryRepository countryRepository) {
        this.quizRepository = quizRepository;
        this.countryRepository = countryRepository;
    }

    public QuizDto execute(String quizId) {
        var quiz = quizRepository.findById(new QuizId(UUID.fromString(quizId)))
                .orElseThrow(() -> new IllegalArgumentException("Quiz not found: " + quizId));

        List<QuizQuestionDto> questions = quiz.getQuestions().stream()
                .map(q -> toDto(q))
                .toList();

        return new QuizDto(quizId, questions, quiz.isComplete());
    }

    private QuizQuestionDto toDto(QuizQuestion q) {
        Country country = countryRepository.findByCode(q.getTargetCountryCode())
                .orElseThrow(() -> new IllegalStateException("Country not found: " + q.getTargetCountryCode().value()));

        List<String> choices = new ArrayList<>(q.getDistractors());
        choices.add(q.getCorrectAnswer());
        Collections.shuffle(choices);

        return new QuizQuestionDto(
                q.getId().value().toString(),
                q.getTargetCountryCode().value(),
                country.getName().value(),
                q.getType().name(),
                Collections.unmodifiableList(choices),
                q.isAnswered(),
                q.isAnswered() ? q.isCorrect() : null
        );
    }
}
