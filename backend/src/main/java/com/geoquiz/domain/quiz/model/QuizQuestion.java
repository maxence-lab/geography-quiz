package com.geoquiz.domain.quiz.model;

import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.quiz.valueobject.QuizAnswer;
import com.geoquiz.domain.quiz.valueobject.QuizQuestionId;
import com.geoquiz.domain.quiz.valueobject.QuizType;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class QuizQuestion {

    private final QuizQuestionId id;
    private final CountryCode targetCountryCode;
    private final QuizType type;
    private final String correctAnswer;
    private final List<String> distractors;
    private boolean answered;
    private QuizAnswer submittedAnswer;
    private boolean correct;

    public QuizQuestion(QuizQuestionId id, CountryCode targetCountryCode, QuizType type, String correctAnswer, List<String> distractors) {
        this.id = Objects.requireNonNull(id, "QuizQuestionId cannot be null");
        this.targetCountryCode = Objects.requireNonNull(targetCountryCode, "targetCountryCode cannot be null");
        this.type = Objects.requireNonNull(type, "QuizType cannot be null");
        Objects.requireNonNull(correctAnswer, "correctAnswer cannot be null");
        if (correctAnswer.isBlank()) throw new IllegalArgumentException("correctAnswer cannot be blank");
        this.correctAnswer = correctAnswer;
        this.distractors = Collections.unmodifiableList(Objects.requireNonNull(distractors, "distractors cannot be null"));
        this.answered = false;
        this.submittedAnswer = null;
        this.correct = false;
    }

    public void answer(QuizAnswer answer) {
        Objects.requireNonNull(answer, "QuizAnswer cannot be null");
        if (answered) throw new IllegalStateException("Question already answered");
        this.submittedAnswer = answer;
        this.correct = answer.value().equals(correctAnswer.trim().toLowerCase());
        this.answered = true;
    }

    public QuizQuestionId getId() { return id; }
    public CountryCode getTargetCountryCode() { return targetCountryCode; }
    public QuizType getType() { return type; }
    public String getCorrectAnswer() { return correctAnswer; }
    public List<String> getDistractors() { return distractors; }
    public boolean isAnswered() { return answered; }
    public boolean isCorrect() { return correct; }
    public QuizAnswer getSubmittedAnswer() { return submittedAnswer; }
}
