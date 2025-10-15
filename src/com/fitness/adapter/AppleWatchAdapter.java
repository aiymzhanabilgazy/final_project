package com.fitness.adapter;

public class AppleWatchAdapter implements HealthDevice {
    private final AppleWatchSDK sdk;

    public AppleWatchAdapter(AppleWatchSDK sdk) {
        this.sdk = sdk;
    }

    public int getHeartRate() {
        return sdk.readPulse();
    }

    public int getSteps() {
        return sdk.readSteps();
    }
}
