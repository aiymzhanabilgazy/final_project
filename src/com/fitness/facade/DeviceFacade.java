package com.fitness.facade;

import com.fitness.adapter.*;

public class DeviceFacade {
    private final HealthDevice device;

    public DeviceFacade(HealthDevice device){
        this.device = device;
    }

    // получить текущий пульс
    public int getCurrentHeartRate(){
        return device.getHeartRate();
    }

    // получить шаги за сегодня
    public int getTodaySteps(){
        return device.getSteps();
    }
}
