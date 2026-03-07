package com.geoquiz.domain.quiz.valueobject;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class QuizTypeTest {

    @Test
    void shouldContainAllExpectedValues() {
        assertThat(QuizType.values())
                .containsExactlyInAnyOrder(
                        QuizType.CAPITALS,
                        QuizType.FLAGS,
                        QuizType.MAP_ZONE,
                        QuizType.REGIONS
                );
    }

    @Test
    void shouldResolveFromValidName() {
        assertThat(QuizType.valueOf("CAPITALS")).isEqualTo(QuizType.CAPITALS);
        assertThat(QuizType.valueOf("FLAGS")).isEqualTo(QuizType.FLAGS);
        assertThat(QuizType.valueOf("MAP_ZONE")).isEqualTo(QuizType.MAP_ZONE);
        assertThat(QuizType.valueOf("REGIONS")).isEqualTo(QuizType.REGIONS);
    }

    @Test
    void shouldThrowOnInvalidName() {
        assertThatThrownBy(() -> QuizType.valueOf("INVALID"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
