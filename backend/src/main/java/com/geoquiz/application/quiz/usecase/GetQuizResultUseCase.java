package com.geoquiz.application.quiz.usecase;

import com.geoquiz.application.quiz.dto.ScoreDto;
import com.geoquiz.domain.quiz.repository.QuizRepository;
import com.geoquiz.domain.quiz.valueobject.QuizId;
import com.geoquiz.domain.quiz.valueobject.Score;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GetQuizResultUseCase {

    private final QuizRepository quizRepository;

    public GetQuizResultUseCase(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public ScoreDto execute(String quizId) {
        var quiz = quizRepository.findById(new QuizId(UUID.fromString(quizId)))
                .orElseThrow(() -> new IllegalArgumentException("Quiz not found: " + quizId));

        Score score = quiz.computeScore();
        return new ScoreDto(score.correct(), score.total(), score.percentage(), score.isPerfect());
    }
}
