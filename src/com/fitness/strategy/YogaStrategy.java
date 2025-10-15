package com.fitness.strategy;

public class YogaStrategy implements CalorieStrategy {
    public double calculateCalories(int bpm, int durationMinutes, double weightKg) {
        return (0.0175 * 3.0 * weightKg) * durationMinutes; // MET ~3
    }
}
