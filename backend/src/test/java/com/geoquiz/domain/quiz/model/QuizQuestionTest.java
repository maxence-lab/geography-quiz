package com.geoquiz.domain.quiz.model;

import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.quiz.valueobject.QuizAnswer;
import com.geoquiz.domain.quiz.valueobject.QuizQuestionId;
import com.geoquiz.domain.quiz.valueobject.QuizType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class QuizQuestionTest {

    private QuizQuestion parisQuestion() {
        return new QuizQuestion(
                QuizQuestionId.generate(),
                new CountryCode("FR"),
                QuizType.CAPITALS,
                "Paris",
                List.of("Lyon", "Marseille", "Bordeaux")
        );
    }

    @Test
    void shouldCreateQuestion() {
        QuizQuestion q = parisQuestion();
        assertThat(q.isAnswered()).isFalse();
        assertThat(q.isCorrect()).isFalse();
        assertThat(q.getSubmittedAnswer()).isNull();
    }

    @Test
    void shouldAnswerCorrectly() {
        QuizQuestion q = parisQuestion();
        q.answer(new QuizAnswer("Paris"));
        assertThat(q.isAnswered()).isTrue();
        assertThat(q.isCorrect()).isTrue();
    }

    @Test
    void shouldAnswerCorrectlyCaseInsensitive() {
        QuizQuestion q = parisQuestion();
        q.answer(new QuizAnswer("PARIS"));
        assertThat(q.isCorrect()).isTrue();
    }

    @Test
    void shouldAnswerIncorrectly() {
        QuizQuestion q = parisQuestion();
        q.answer(new QuizAnswer("Lyon"));
        assertThat(q.isAnswered()).isTrue();
        assertThat(q.isCorrect()).isFalse();
    }

    @Test
    void shouldThrowWhenAnsweredTwice() {
        QuizQuestion q = parisQuestion();
        q.answer(new QuizAnswer("Paris"));
        assertThatThrownBy(() -> q.answer(new QuizAnswer("Paris")))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void shouldThrowOnNullAnswer() {
        assertThatThrownBy(() -> parisQuestion().answer(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldReturnUnmodifiableDistractors() {
        QuizQuestion q = parisQuestion();
        assertThatThrownBy(() -> q.getDistractors().add("Extra"))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldThrowOnBlankCorrectAnswer() {
        assertThatThrownBy(() -> new QuizQuestion(
                QuizQuestionId.generate(), new CountryCode("FR"), QuizType.CAPITALS, "  ", List.of()))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
