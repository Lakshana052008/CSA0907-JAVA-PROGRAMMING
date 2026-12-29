package com.healthcentre.model;
public class AppointmentPatient extends Patient {
    public AppointmentPatient(String id, String name, int age) {
        super(id, name, age);
    }
    @Override
    public String category() { return "APPOINTMENT"; }
    @Override
    public int calculatePriority() {
        return Math.min(APPOINTMENT, super.calculatePriority());   // seniors stay at SENIOR
    }
}
