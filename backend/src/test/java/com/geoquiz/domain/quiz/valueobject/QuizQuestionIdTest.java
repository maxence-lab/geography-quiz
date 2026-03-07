package com.geoquiz.domain.quiz.valueobject;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class QuizQuestionIdTest {

    @Test
    void shouldCreateFromUUID() {
        UUID uuid = UUID.randomUUID();
        assertThat(new QuizQuestionId(uuid).value()).isEqualTo(uuid);
    }

    @Test
    void shouldThrowOnNull() {
        assertThatThrownBy(() -> new QuizQuestionId(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldGenerateUniqueIds() {
        QuizQuestionId id1 = QuizQuestionId.generate();
        QuizQuestionId id2 = QuizQuestionId.generate();
        assertThat(id1).isNotEqualTo(id2);
    }

    @Test
    void shouldBeEqualForSameUUID() {
        UUID uuid = UUID.randomUUID();
        assertThat(new QuizQuestionId(uuid)).isEqualTo(new QuizQuestionId(uuid));
    }
}
