package com.geoquiz.domain.quiz.valueobject;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class QuizConfigTest {

    @Test
    void shouldCreateValidConfig() {
        QuizConfig config = new QuizConfig(QuizType.CAPITALS, QuizDifficulty.MEDIUM, 10);
        assertThat(config.type()).isEqualTo(QuizType.CAPITALS);
        assertThat(config.difficulty()).isEqualTo(QuizDifficulty.MEDIUM);
        assertThat(config.questionCount()).isEqualTo(10);
    }

    @Test
    void shouldAllowMinQuestionCount() {
        assertThat(new QuizConfig(QuizType.FLAGS, QuizDifficulty.EASY, 5).questionCount()).isEqualTo(5);
    }

    @Test
    void shouldAllowMaxQuestionCount() {
        assertThat(new QuizConfig(QuizType.FLAGS, QuizDifficulty.EASY, 50).questionCount()).isEqualTo(50);
    }

    @Test
    void shouldThrowWhenTypeIsNull() {
        assertThatThrownBy(() -> new QuizConfig(null, QuizDifficulty.EASY, 10))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldThrowWhenDifficultyIsNull() {
        assertThatThrownBy(() -> new QuizConfig(QuizType.FLAGS, null, 10))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldThrowWhenQuestionCountTooLow() {
        assertThatThrownBy(() -> new QuizConfig(QuizType.FLAGS, QuizDifficulty.EASY, 4))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldThrowWhenQuestionCountTooHigh() {
        assertThatThrownBy(() -> new QuizConfig(QuizType.FLAGS, QuizDifficulty.EASY, 51))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
