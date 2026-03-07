package com.geoquiz.domain.quiz.model;

import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.quiz.valueobject.QuizAnswer;
import com.geoquiz.domain.quiz.valueobject.QuizConfig;
import com.geoquiz.domain.quiz.valueobject.QuizDifficulty;
import com.geoquiz.domain.quiz.valueobject.QuizId;
import com.geoquiz.domain.quiz.valueobject.QuizQuestionId;
import com.geoquiz.domain.quiz.valueobject.QuizType;
import com.geoquiz.domain.quiz.valueobject.Score;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class QuizTest {

    private QuizQuestion question(String correctAnswer) {
        return new QuizQuestion(
                QuizQuestionId.generate(),
                new CountryCode("FR"),
                QuizType.CAPITALS,
                correctAnswer,
                List.of()
        );
    }

    private Quiz quizWith(QuizQuestion... questions) {
        return new Quiz(
                QuizId.generate(),
                new QuizConfig(QuizType.CAPITALS, QuizDifficulty.MEDIUM, 5),
                List.of(questions)
        );
    }

    @Test
    void shouldNotBeCompleteInitially() {
        Quiz quiz = quizWith(question("Paris"), question("Berlin"));
        assertThat(quiz.isComplete()).isFalse();
    }

    @Test
    void shouldBeCompleteWhenAllAnswered() {
        QuizQuestion q1 = question("Paris");
        QuizQuestion q2 = question("Berlin");
        Quiz quiz = quizWith(q1, q2);
        quiz.answerQuestion(q1.getId(), new QuizAnswer("Paris"));
        quiz.answerQuestion(q2.getId(), new QuizAnswer("Berlin"));
        assertThat(quiz.isComplete()).isTrue();
    }

    @Test
    void shouldComputeScore() {
        QuizQuestion q1 = question("Paris");
        QuizQuestion q2 = question("Berlin");
        Quiz quiz = quizWith(q1, q2);
        quiz.answerQuestion(q1.getId(), new QuizAnswer("Paris"));
        quiz.answerQuestion(q2.getId(), new QuizAnswer("Wrong"));
        Score score = quiz.computeScore();
        assertThat(score.correct()).isEqualTo(1);
        assertThat(score.total()).isEqualTo(2);
    }

    @Test
    void shouldThrowWhenQuestionNotFound() {
        Quiz quiz = quizWith(question("Paris"));
        assertThatThrownBy(() -> quiz.answerQuestion(QuizQuestionId.generate(), new QuizAnswer("Paris")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldThrowOnNullQuestionId() {
        Quiz quiz = quizWith(question("Paris"));
        assertThatThrownBy(() -> quiz.answerQuestion(null, new QuizAnswer("Paris")))
                .isInstanceOf(NullPointerException.class);
    }
}
