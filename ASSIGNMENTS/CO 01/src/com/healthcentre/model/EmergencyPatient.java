package com.healthcentre.model;
public class EmergencyPatient extends Patient {
    private final String reason;
    public EmergencyPatient(String id, String name, int age) {
        this(id, name, age, "Not recorded");            // constructor chaining with this
    }
    public EmergencyPatient(String id, String name, int age, String reason) {
        super(id, name, age);
        this.reason = requireText(reason, "Reason");
    }
    public String getReason() { return reason; }
    @Override
    public String category() { return "EMERGENCY"; }
    @Override
    public int calculatePriority() { return EMERGENCY; }
}
