// File: app/Main.java
package com.fitness.app;

import com.fitness.builder.WorkoutPlan;
import com.fitness.observer.*;
import com.fitness.adapter.*;
import com.fitness.facade.DeviceFacade;
import com.fitness.strategy.*;
import com.fitness.bridge.*;

public class Main {
    public static void main(String[] args) {

        // ✅ 1) BUILDER — создание плана
        WorkoutPlan plan = new WorkoutPlan.Builder()
                .setName("Morning Blast")
                .setDurationMinutes(40)
                .setLevel("beginner")
                .setGoal("lose-weight")
                .addExercise("Warm-up 5 min")
                .addExercise("Running 20 min")
                .addExercise("Bodyweight circuit 15 min")
                .build();

        System.out.println("Created plan: " + plan);


        // ✅ 2) OBSERVER — наблюдатели за пульсом
        HeartRateSubject hrSubject = new HeartRateSubject();
        hrSubject.register(new DashboardObserver("MainScreen"));
        hrSubject.register(new CoachObserver("Alex"));


        // ✅ 3) ADAPTER + FACADE
        FitbitSDK fitbitSdk = new FitbitSDK();
        HealthDevice fitbit = new FitbitAdapter(fitbitSdk);
        DeviceFacade facade = new DeviceFacade(fitbit);

        int hr = facade.getCurrentHeartRate();
        int steps = facade.getTodaySteps();
        System.out.println("Facade -> HR=" + hr + ", steps=" + steps);

        // уведомляем наблюдателей
        hrSubject.setHeartRate(hr);


        // ✅ 4) STRATEGY — расчет калорий
        CalorieStrategy running = new RunningStrategy();
        double calories = running.calculateCalories(hr, plan.getDurationMinutes(), 70.0);
        System.out.printf("Estimated calories burned: %.2f kcal\n", calories);


        // ✅ 5) BRIDGE — запуск тренировки
        WorkoutDevice device = new SmartwatchDevice();
        Workout workout = new CardioWorkout(device, plan.getDurationMinutes());
        workout.start();


        // ✅ 6) Переключение на другое устройство (Apple Watch)
        AppleWatchSDK aw = new AppleWatchSDK();
        HealthDevice apple = new AppleWatchAdapter(aw);
        DeviceFacade facade2 = new DeviceFacade(apple);
        int hr2 = facade2.getCurrentHeartRate();
        hrSubject.setHeartRate(hr2);

        System.out.println("\n✅ Program finished!");
    }
}
