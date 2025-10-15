package com.fitness.strategy;

public class StrengthStrategy implements CalorieStrategy {
    public double calculateCalories(int bpm, int durationMinutes, double weightKg) {
        return (0.0175 * 6.0 * weightKg) * durationMinutes; // MET ~6
    }
}
