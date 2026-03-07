package com.geoquiz.domain.quiz.valueobject;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.within;

class ScoreTest {

    @Test
    void shouldCreateValidScore() {
        Score score = new Score(7, 10);
        assertThat(score.correct()).isEqualTo(7);
        assertThat(score.total()).isEqualTo(10);
    }

    @Test
    void shouldAllowZeroCorrect() {
        assertThat(new Score(0, 10).correct()).isEqualTo(0);
    }

    @Test
    void shouldAllowPerfectScore() {
        assertThat(new Score(10, 10).correct()).isEqualTo(10);
    }

    @Test
    void shouldThrowWhenTotalIsZero() {
        assertThatThrownBy(() -> new Score(0, 0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldThrowWhenTotalIsNegative() {
        assertThatThrownBy(() -> new Score(0, -1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldThrowWhenCorrectIsNegative() {
        assertThatThrownBy(() -> new Score(-1, 10))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldThrowWhenCorrectExceedsTotal() {
        assertThatThrownBy(() -> new Score(11, 10))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldComputePercentage() {
        assertThat(new Score(7, 10).percentage()).isCloseTo(70.0, within(0.01));
        assertThat(new Score(1, 3).percentage()).isCloseTo(33.33, within(0.01));
    }

    @Test
    void shouldReturnTrueForPerfectScore() {
        assertThat(new Score(10, 10).isPerfect()).isTrue();
    }

    @Test
    void shouldReturnFalseForImperfectScore() {
        assertThat(new Score(9, 10).isPerfect()).isFalse();
    }
}
