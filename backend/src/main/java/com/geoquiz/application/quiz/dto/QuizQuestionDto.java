package com.geoquiz.application.quiz.dto;

import java.util.List;

public record QuizQuestionDto(
        String id,
        String targetCountryCode,
        String targetCountryName,
        String type,
        List<String> choices,
        boolean answered,
        Boolean correct
) {}
