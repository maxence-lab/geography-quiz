package com.geoquiz.domain.quiz.model;

import com.geoquiz.domain.quiz.valueobject.QuizAnswer;
import com.geoquiz.domain.quiz.valueobject.QuizConfig;
import com.geoquiz.domain.quiz.valueobject.QuizId;
import com.geoquiz.domain.quiz.valueobject.QuizQuestionId;
import com.geoquiz.domain.quiz.valueobject.Score;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Quiz {

    private final QuizId id;
    private final QuizConfig config;
    private final List<QuizQuestion> questions;

    public Quiz(QuizId id, QuizConfig config, List<QuizQuestion> questions) {
        this.id = Objects.requireNonNull(id, "QuizId cannot be null");
        this.config = Objects.requireNonNull(config, "QuizConfig cannot be null");
        this.questions = Collections.unmodifiableList(Objects.requireNonNull(questions, "questions cannot be null"));
    }

    public void answerQuestion(QuizQuestionId questionId, QuizAnswer answer) {
        Objects.requireNonNull(questionId, "QuizQuestionId cannot be null");
        Objects.requireNonNull(answer, "QuizAnswer cannot be null");
        QuizQuestion question = questions.stream()
                .filter(q -> q.getId().equals(questionId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Question not found: " + questionId.value()));
        question.answer(answer);
    }

    public Score computeScore() {
        int correct = (int) questions.stream().filter(QuizQuestion::isCorrect).count();
        return new Score(correct, questions.size());
    }

    public boolean isComplete() {
        return questions.stream().allMatch(QuizQuestion::isAnswered);
    }

    public QuizId getId() { return id; }
    public QuizConfig getConfig() { return config; }
    public List<QuizQuestion> getQuestions() { return questions; }
}
