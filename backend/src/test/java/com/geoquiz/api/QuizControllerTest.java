package com.geoquiz.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.geoquiz.application.quiz.dto.QuizDto;
import com.geoquiz.application.quiz.dto.QuizStartedDto;
import com.geoquiz.application.quiz.dto.ScoreDto;
import com.geoquiz.application.quiz.usecase.AnswerQuestionUseCase;
import com.geoquiz.application.quiz.usecase.GetQuizResultUseCase;
import com.geoquiz.application.quiz.usecase.GetQuizUseCase;
import com.geoquiz.application.quiz.usecase.StartQuizUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(QuizController.class)
class QuizControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private StartQuizUseCase startQuizUseCase;

    @MockitoBean
    private AnswerQuestionUseCase answerQuestionUseCase;

    @MockitoBean
    private GetQuizUseCase getQuizUseCase;

    @MockitoBean
    private GetQuizResultUseCase getQuizResultUseCase;

    private final String quizId = UUID.randomUUID().toString();
    private final String questionId = UUID.randomUUID().toString();

    @Test
    void shouldStartQuizAndReturn201() throws Exception {
        when(startQuizUseCase.execute("CAPITALS", "EASY", 5))
                .thenReturn(new QuizStartedDto(quizId, UUID.randomUUID().toString()));

        mockMvc.perform(post("/api/quizzes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new StartQuizRequest("CAPITALS", "EASY", 5))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.quizId").value(quizId));
    }

    @Test
    void shouldReturn409WhenNotEnoughCountries() throws Exception {
        when(startQuizUseCase.execute(any(), any(), any(int.class)))
                .thenThrow(new IllegalStateException("Not enough countries"));

        mockMvc.perform(post("/api/quizzes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new StartQuizRequest("CAPITALS", "EASY", 5))))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void shouldAnswerQuestionAndReturnResult() throws Exception {
        when(answerQuestionUseCase.execute(quizId, questionId, "Paris")).thenReturn(true);

        mockMvc.perform(post("/api/quizzes/{quizId}/questions/{questionId}/answer", quizId, questionId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new AnswerRequest("Paris"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.correct").value(true));
    }

    @Test
    void shouldReturn400WhenQuizNotFound() throws Exception {
        doThrow(new IllegalArgumentException("Quiz not found"))
                .when(answerQuestionUseCase).execute(eq(quizId), eq(questionId), any());

        mockMvc.perform(post("/api/quizzes/{quizId}/questions/{questionId}/answer", quizId, questionId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new AnswerRequest("Paris"))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void shouldGetQuiz() throws Exception {
        when(getQuizUseCase.execute(quizId))
                .thenReturn(new QuizDto(quizId, List.of(), false));

        mockMvc.perform(get("/api/quizzes/{quizId}", quizId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(quizId))
                .andExpect(jsonPath("$.complete").value(false));
    }

    @Test
    void shouldReturnScore() throws Exception {
        when(getQuizResultUseCase.execute(quizId))
                .thenReturn(new ScoreDto(4, 5, 80.0, false));

        mockMvc.perform(get("/api/quizzes/{quizId}/result", quizId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.correct").value(4))
                .andExpect(jsonPath("$.total").value(5))
                .andExpect(jsonPath("$.percentage").value(80.0))
                .andExpect(jsonPath("$.perfect").value(false));
    }
}
