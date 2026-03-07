package com.geoquiz.application.quiz.dto;

public record ScoreDto(int correct, int total, double percentage, boolean perfect) {}
