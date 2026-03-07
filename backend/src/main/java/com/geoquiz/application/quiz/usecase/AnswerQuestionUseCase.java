package com.geoquiz.application.quiz.usecase;

import com.geoquiz.domain.quiz.model.QuizQuestion;
import com.geoquiz.domain.quiz.repository.QuizRepository;
import com.geoquiz.domain.quiz.valueobject.QuizAnswer;
import com.geoquiz.domain.quiz.valueobject.QuizId;
import com.geoquiz.domain.quiz.valueobject.QuizQuestionId;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AnswerQuestionUseCase {

    private final QuizRepository quizRepository;

    public AnswerQuestionUseCase(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public boolean execute(String quizId, String questionId, String answer) {
        var qId = new QuizQuestionId(UUID.fromString(questionId));
        var quiz = quizRepository.findById(new QuizId(UUID.fromString(quizId)))
                .orElseThrow(() -> new IllegalArgumentException("Quiz not found: " + quizId));

        quiz.answerQuestion(qId, new QuizAnswer(answer));
        quizRepository.save(quiz);

        return quiz.getQuestions().stream()
                .filter(q -> q.getId().equals(qId))
                .findFirst()
                .map(QuizQuestion::isCorrect)
                .orElseThrow();
    }
}
