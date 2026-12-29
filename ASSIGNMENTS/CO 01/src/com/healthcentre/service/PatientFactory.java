package com.healthcentre.service;
import com.healthcentre.model.*;
public final class PatientFactory {
    private PatientFactory() { }
    /** CSV line: id,name,age,category,subsidy */
    public static Patient fromCsv(String line) {
        String[] f = line.split(",", -1);
        if (f.length != 5) throw new IllegalArgumentException("Expected 5 fields");
        int age;
        try {
            age = Integer.parseInt(f[2].trim());          // String to int conversion
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Age is not a number: " + f[2]);
        }
        Patient p = switch (f[3].trim().toUpperCase()) {
            case "WALKIN" -> new WalkInPatient(f[0], f[1], age);
            case "APPOINTMENT" -> new AppointmentPatient(f[0], f[1], age);
            case "EMERGENCY" -> new EmergencyPatient(f[0], f[1], age);
            default -> throw new IllegalArgumentException("Unknown category: " + f[3]);
        };
        p.setSubsidyEligible(Boolean.parseBoolean(f[4].trim()));
        return p;
    }
}
