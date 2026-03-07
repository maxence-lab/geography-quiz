package com.geoquiz.application.quiz.dto;

import java.util.List;

public record QuizDto(String id, List<QuizQuestionDto> questions, boolean complete) {}
