package com.fitness.observer;

public class DashboardObserver implements HeartRateObserver {
    private final String id;

    public DashboardObserver(String id) {
        this.id = id;
    }

    public void update(int bpm) {
        System.out.println("[Dashboard " + id + "] Heart rate: " + bpm + " bpm");
    }
}
