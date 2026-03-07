package com.geoquiz.domain.quiz.valueobject;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class QuizIdTest {

    @Test
    void shouldCreateFromUUID() {
        UUID uuid = UUID.randomUUID();
        assertThat(new QuizId(uuid).value()).isEqualTo(uuid);
    }

    @Test
    void shouldThrowOnNull() {
        assertThatThrownBy(() -> new QuizId(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldGenerateUniqueIds() {
        QuizId id1 = QuizId.generate();
        QuizId id2 = QuizId.generate();
        assertThat(id1).isNotEqualTo(id2);
    }

    @Test
    void shouldBeEqualForSameUUID() {
        UUID uuid = UUID.randomUUID();
        assertThat(new QuizId(uuid)).isEqualTo(new QuizId(uuid));
    }
}
