package com.fitness.bridge;

public class CardioWorkout extends Workout {
    public CardioWorkout(WorkoutDevice device, int durationMinutes) {
        super(device, durationMinutes);
    }

    public void start() {
        device.runWorkout("Cardio", durationMinutes);
    }
}
