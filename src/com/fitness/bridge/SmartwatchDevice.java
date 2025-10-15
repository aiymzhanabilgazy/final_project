package com.fitness.bridge;

public class SmartwatchDevice implements WorkoutDevice {
    public void runWorkout(String workoutType, int durationMinutes) {
        System.out.println("[Smartwatch] Running " + workoutType + " for " + durationMinutes + " min");
    }
}
