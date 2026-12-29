package com.healthcentre.model;
import java.time.LocalDateTime;
public class Appointment {
    private final int token;
    private final Patient patient;       // association: Appointment has-a Patient
    private final Doctor doctor;         // association: Appointment has-a Doctor
    private final LocalDateTime time;
    private final ConsultationMode mode;
    public Appointment(int token, Patient patient, Doctor doctor, LocalDateTime time) {
        this(token, patient, doctor, time, ConsultationMode.IN_PERSON);
    }
    public Appointment(int token, Patient patient, Doctor doctor, LocalDateTime time,
                       ConsultationMode mode) {
        if (token <= 0 || patient == null || doctor == null || time == null || mode == null) {
            throw new IllegalArgumentException("Incomplete appointment");
        }
        if (mode == ConsultationMode.TELE && patient instanceof EmergencyPatient) {
            throw new IllegalArgumentException("Emergency cases cannot use tele-consultation");
        }
        this.token = token;
        this.patient = patient;
        this.doctor = doctor;
        this.time = time;
        this.mode = mode;
    }
    public int getToken() { return token; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public LocalDateTime getTime() { return time; }
    public ConsultationMode getMode() { return mode; }
}
