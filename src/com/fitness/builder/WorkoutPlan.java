package com.fitness.builder;

import java.util.*;

public class WorkoutPlan {
    private final String name;
    private final int durationMinutes;
    private final List<String> exercises;
    private final String level; // beginner/medium/advanced
    private final String goal; // lose-weight/muscle/endurance

    private WorkoutPlan(Builder b) {
        this.name = b.name;
        this.durationMinutes = b.durationMinutes;
        this.exercises = Collections.unmodifiableList(new ArrayList<>(b.exercises));
        this.level = b.level;
        this.goal = b.goal;
    }

    public String getName() { return name; }
    public int getDurationMinutes() { return durationMinutes; }
    public List<String> getExercises() { return exercises; }
    public String getLevel() { return level; }
    public String getGoal() { return goal; }

    @Override
    public String toString() {
        return String.format("WorkoutPlan[name=%s,duration=%d,level=%s,goal=%s,exercises=%s]",
                name, durationMinutes, level, goal, exercises);
    }

    public static class Builder {
        private String name = "Custom Plan";
        private int durationMinutes = 30;
        private List<String> exercises = new ArrayList<>();
        private String level = "medium";
        private String goal = "general";

        public Builder setName(String name){ this.name = name; return this; }
        public Builder setDurationMinutes(int minutes){ this.durationMinutes = minutes; return this; }
        public Builder addExercise(String ex){ this.exercises.add(ex); return this; }
        public Builder setLevel(String level){ this.level = level; return this; }
        public Builder setGoal(String goal){ this.goal = goal; return this; }
        public WorkoutPlan build(){ return new WorkoutPlan(this); }
    }
}

