package com.fitness.bridge;

public class YogaWorkout extends Workout {
    public YogaWorkout(WorkoutDevice device, int durationMinutes) {
        super(device, durationMinutes);
    }

    public void start() {
        device.runWorkout("Yoga", durationMinutes);
    }
}
