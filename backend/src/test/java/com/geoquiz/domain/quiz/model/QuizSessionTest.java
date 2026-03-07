package com.geoquiz.domain.quiz.model;

import com.geoquiz.domain.quiz.valueobject.QuizId;
import com.geoquiz.domain.quiz.valueobject.QuizSessionId;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class QuizSessionTest {

    private QuizSession newSession() {
        return new QuizSession(QuizSessionId.generate(), QuizId.generate());
    }

    @Test
    void shouldCreateSessionWithStartTime() {
        QuizSession session = newSession();
        assertThat(session.getStartedAt()).isNotNull();
        assertThat(session.getCompletedAt()).isNull();
        assertThat(session.isCompleted()).isFalse();
    }

    @Test
    void shouldCompleteSession() {
        QuizSession session = newSession();
        session.complete();
        assertThat(session.isCompleted()).isTrue();
        assertThat(session.getCompletedAt()).isNotNull();
    }

    @Test
    void shouldThrowWhenCompletedTwice() {
        QuizSession session = newSession();
        session.complete();
        assertThatThrownBy(session::complete)
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void shouldThrowOnNullSessionId() {
        assertThatThrownBy(() -> new QuizSession(null, QuizId.generate()))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldThrowOnNullQuizId() {
        assertThatThrownBy(() -> new QuizSession(QuizSessionId.generate(), null))
                .isInstanceOf(NullPointerException.class);
    }
}
