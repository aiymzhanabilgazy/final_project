package com.fitness.observer;

public class CoachObserver implements HeartRateObserver {
    private final String coachName;
    public CoachObserver(String coachName){ this.coachName = coachName; }

    public void update(int bpm){
        if(bpm > 180) {
            System.out.println("[Coach " + coachName + "] WARNING: very high BPM: " + bpm);
        } else if(bpm < 40) {
            System.out.println("[Coach " + coachName + "] ALERT: very low BPM: " + bpm);
        } else {
            System.out.println("[Coach " + coachName + "] BPM OK: " + bpm);
        }
    }
}

