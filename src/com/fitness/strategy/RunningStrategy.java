package com.fitness.strategy;

public class RunningStrategy implements CalorieStrategy {
    public double calculateCalories(int bpm, int durationMinutes, double weightKg) {
// упрощённая формула
        return (0.0175 * 9.8 * weightKg) * durationMinutes; // MET ~9.8
    }
}
