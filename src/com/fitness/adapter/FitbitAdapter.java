package com.fitness.adapter;

public class FitbitAdapter implements HealthDevice {
    private final FitbitSDK sdk;

    public FitbitAdapter(FitbitSDK sdk) {
        this.sdk = sdk;
    }

    public int getHeartRate() {
        return sdk.fetchPulse();
    }

    public int getSteps() {
        return sdk.fetchStepsToday();
    }
}
