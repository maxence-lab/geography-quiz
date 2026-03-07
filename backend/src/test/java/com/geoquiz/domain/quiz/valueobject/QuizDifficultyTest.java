package com.geoquiz.domain.quiz.valueobject;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class QuizDifficultyTest {

    @Test
    void shouldContainAllExpectedValues() {
        assertThat(QuizDifficulty.values())
                .containsExactlyInAnyOrder(
                        QuizDifficulty.EASY,
                        QuizDifficulty.MEDIUM,
                        QuizDifficulty.HARD
                );
    }

    @Test
    void shouldResolveFromValidName() {
        assertThat(QuizDifficulty.valueOf("EASY")).isEqualTo(QuizDifficulty.EASY);
        assertThat(QuizDifficulty.valueOf("MEDIUM")).isEqualTo(QuizDifficulty.MEDIUM);
        assertThat(QuizDifficulty.valueOf("HARD")).isEqualTo(QuizDifficulty.HARD);
    }

    @Test
    void shouldThrowOnInvalidName() {
        assertThatThrownBy(() -> QuizDifficulty.valueOf("INVALID"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
