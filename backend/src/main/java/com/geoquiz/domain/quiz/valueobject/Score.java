package com.geoquiz.domain.quiz.valueobject;

public record Score(int correct, int total) {
    public Score {
        if (total < 1) {
            throw new IllegalArgumentException("Total must be at least 1, got: " + total);
        }
        if (correct < 0) {
            throw new IllegalArgumentException("Correct cannot be negative, got: " + correct);
        }
        if (correct > total) {
            throw new IllegalArgumentException("Correct (" + correct + ") cannot exceed total (" + total + ")");
        }
    }

    public double percentage() {
        return (double) correct / total * 100;
    }

    public boolean isPerfect() {
        return correct == total;
    }
}
