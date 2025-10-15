package com.fitness.observer;

import java.util.*;

public class HeartRateSubject {
    private final List<HeartRateObserver> observers = new ArrayList<>();
    private int currentBpm;

    public void register(HeartRateObserver o){ observers.add(o); }
    public void unregister(HeartRateObserver o){ observers.remove(o); }

    public void setHeartRate(int bpm){
        this.currentBpm = bpm;
        notifyObservers();
    }

    public int getHeartRate(){ return currentBpm; }

    private void notifyObservers(){
        for(HeartRateObserver o : new ArrayList<>(observers)){
            o.update(currentBpm);
        }
    }
}

