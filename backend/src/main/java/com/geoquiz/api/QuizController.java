package com.geoquiz.api;

import com.geoquiz.application.quiz.dto.AnswerResultDto;
import com.geoquiz.application.quiz.dto.QuizDto;
import com.geoquiz.application.quiz.dto.QuizStartedDto;
import com.geoquiz.application.quiz.dto.ScoreDto;
import com.geoquiz.application.quiz.usecase.AnswerQuestionUseCase;
import com.geoquiz.application.quiz.usecase.GetQuizResultUseCase;
import com.geoquiz.application.quiz.usecase.GetQuizUseCase;
import com.geoquiz.application.quiz.usecase.StartQuizUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {

    private final StartQuizUseCase startQuizUseCase;
    private final GetQuizUseCase getQuizUseCase;
    private final AnswerQuestionUseCase answerQuestionUseCase;
    private final GetQuizResultUseCase getQuizResultUseCase;

    public QuizController(StartQuizUseCase startQuizUseCase,
                          GetQuizUseCase getQuizUseCase,
                          AnswerQuestionUseCase answerQuestionUseCase,
                          GetQuizResultUseCase getQuizResultUseCase) {
        this.startQuizUseCase = startQuizUseCase;
        this.getQuizUseCase = getQuizUseCase;
        this.answerQuestionUseCase = answerQuestionUseCase;
        this.getQuizResultUseCase = getQuizResultUseCase;
    }

    @PostMapping
    public ResponseEntity<QuizStartedDto> startQuiz(@RequestBody StartQuizRequest request) {
        QuizStartedDto result = startQuizUseCase.execute(request.type(), request.difficulty(), request.questionCount());
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping("/{quizId}")
    public QuizDto getQuiz(@PathVariable String quizId) {
        return getQuizUseCase.execute(quizId);
    }

    @PostMapping("/{quizId}/questions/{questionId}/answer")
    public AnswerResultDto answerQuestion(@PathVariable String quizId,
                                          @PathVariable String questionId,
                                          @RequestBody AnswerRequest request) {
        boolean correct = answerQuestionUseCase.execute(quizId, questionId, request.answer());
        return new AnswerResultDto(correct);
    }

    @GetMapping("/{quizId}/result")
    public ScoreDto getResult(@PathVariable String quizId) {
        return getQuizResultUseCase.execute(quizId);
    }
}
