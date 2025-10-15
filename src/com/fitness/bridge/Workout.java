package com.fitness.bridge;

public abstract class Workout {
    protected WorkoutDevice device;
    protected int durationMinutes;

    public Workout(WorkoutDevice device, int durationMinutes) {
        this.device = device;
        this.durationMinutes = durationMinutes;
    }

    public abstract void start();
}
