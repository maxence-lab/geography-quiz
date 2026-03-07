package com.geoquiz.domain.quiz.valueobject;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class QuizAnswerTest {

    @Test
    void shouldNormalizeToLowerCase() {
        assertThat(new QuizAnswer("Paris").value()).isEqualTo("paris");
    }

    @Test
    void shouldTrimWhitespace() {
        assertThat(new QuizAnswer("  paris  ").value()).isEqualTo("paris");
    }

    @Test
    void shouldNormalizeMixedCase() {
        assertThat(new QuizAnswer("  PARIS  ").value()).isEqualTo("paris");
    }

    @Test
    void shouldThrowOnNull() {
        assertThatThrownBy(() -> new QuizAnswer(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldThrowOnBlank() {
        assertThatThrownBy(() -> new QuizAnswer("   "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldThrowOnEmpty() {
        assertThatThrownBy(() -> new QuizAnswer(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldBeEqualForSameNormalizedValue() {
        assertThat(new QuizAnswer("Paris")).isEqualTo(new QuizAnswer("paris"));
        assertThat(new QuizAnswer("PARIS")).isEqualTo(new QuizAnswer("paris"));
    }
}
