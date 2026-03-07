package com.geoquiz.domain.quiz.valueobject;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class QuizSessionIdTest {

    @Test
    void shouldCreateFromUUID() {
        UUID uuid = UUID.randomUUID();
        assertThat(new QuizSessionId(uuid).value()).isEqualTo(uuid);
    }

    @Test
    void shouldThrowOnNull() {
        assertThatThrownBy(() -> new QuizSessionId(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldGenerateUniqueIds() {
        QuizSessionId id1 = QuizSessionId.generate();
        QuizSessionId id2 = QuizSessionId.generate();
        assertThat(id1).isNotEqualTo(id2);
    }

    @Test
    void shouldBeEqualForSameUUID() {
        UUID uuid = UUID.randomUUID();
        assertThat(new QuizSessionId(uuid)).isEqualTo(new QuizSessionId(uuid));
    }
}
