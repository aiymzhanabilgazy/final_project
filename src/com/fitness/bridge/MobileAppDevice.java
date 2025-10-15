package com.fitness.bridge;

public class MobileAppDevice implements WorkoutDevice {
    public void runWorkout(String workoutType, int durationMinutes) {
        System.out.println("[MobileApp] Running " + workoutType + " for " + durationMinutes + " min");
    }
}
