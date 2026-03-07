package com.geoquiz.api;

public record StartQuizRequest(String type, String difficulty, int questionCount) {}
