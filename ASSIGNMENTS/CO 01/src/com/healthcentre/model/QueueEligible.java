package com.healthcentre.model;
public interface QueueEligible {
    int EMERGENCY = 1, SENIOR = 2, APPOINTMENT = 3, WALK_IN = 4;   // smaller = served first
    int SENIOR_AGE = 60;
    int calculatePriority();
    static boolean isSenior(int age) {
        return age >= SENIOR_AGE;
    }
}
