package com.healthcentre.service;
import com.healthcentre.model.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
/** Services of one centre branch for one day. All storage uses arrays. */
public class Branch {
    private static final int MAX = 100;
    private final String code;
    private final LocalDate date;
    private final FeePolicy feePolicy;
    private final TokenGenerator tokens = new TokenGenerator();
    private final Patient[] patients = new Patient[MAX];
    private final Doctor[] doctors = new Doctor[MAX];
    private final Appointment[][] schedule = new Appointment[MAX][];   // jagged: one row per doctor
    private final Appointment[] waiting = new Appointment[MAX];
    private final Bill[] bills = new Bill[MAX];
    private int patientCount, doctorCount, waitingCount, billCount;
    public Branch(String code, LocalDate date, FeePolicy feePolicy) {
        this.code = code;
        this.date = date;
        this.feePolicy = feePolicy;
    }
    public void addDoctor(Doctor d) {
        if (indexOf(d) >= 0 || doctorCount == MAX) {
            throw new IllegalArgumentException("Duplicate doctor or list full");
        }
        doctors[doctorCount] = d;
        schedule[doctorCount++] = new Appointment[d.getSlotCount()];
    }
    public void register(Patient p) {
        if (findPatient(p.getId()) != null) {
            throw new IllegalArgumentException("Duplicate patient ID " + p.getId());
        }
        if (patientCount == MAX) {
            throw new IllegalStateException("Patient register is full");
        }
        patients[patientCount++] = p;
    }
    public Patient findPatient(String id) {
        for (int i = 0; i < patientCount; i++) {
            if (patients[i].getId().equals(id)) return patients[i];
        }
        return null;
    }
    private int indexOf(Doctor d) {
        for (int i = 0; i < doctorCount; i++) {
            if (doctors[i].equals(d)) return i;
        }
        return -1;
    }
    public int nextFreeSlot(Doctor d) {
        int row = requireDoctor(d);
        for (int s = 0; s < schedule[row].length; s++) {
            if (schedule[row][s] == null) return s;
        }
        return -1;                                   // no slot available
    }
    /** Overload 1: next free slot, in person. */
    public Appointment book(Patient p, Doctor d) {
        int slot = nextFreeSlot(d);
        if (slot < 0) throw new IllegalStateException("No slot available for " + d.getName());
        return book(p, d, slot, ConsultationMode.IN_PERSON);
    }
    /** Overload 2: chosen slot and mode. */
    public Appointment book(Patient p, Doctor d, int slot, ConsultationMode mode) {
        int row = requireDoctor(d);
        if (p == null || findPatient(p.getId()) == null) {
            throw new IllegalArgumentException("Patient is not registered");
        }
        if (slot < 0 || slot >= schedule[row].length) {
            throw new IllegalArgumentException("No such slot: " + slot);
        }
        if (schedule[row][slot] != null) {
            throw new IllegalStateException("Slot already booked");
        }
        LocalDateTime time = LocalDateTime.of(date, d.getSlot(slot));
        for (int r = 0; r < doctorCount; r++) {
            for (Appointment a : schedule[r]) {
                if (a != null && a.getPatient().equals(p) && a.getTime().equals(time)) {
                    throw new IllegalStateException("Patient already booked at " + time);
                }
            }
        }
        if (waitingCount == MAX) throw new IllegalStateException("Waiting list is full");
        // validate everything before consuming a token
        if (mode == ConsultationMode.TELE && p instanceof EmergencyPatient) {
            throw new IllegalArgumentException("Emergency cases cannot use tele-consultation");
        }
        Appointment a = new Appointment(tokens.next(), p, d, time, mode);
        schedule[row][slot] = a;
        waiting[waitingCount++] = a;
        return a;
    }
    /** Emergencies need no slot: they join the queue directly. */
    public Appointment admitEmergency(EmergencyPatient p, Doctor d, LocalDateTime now) {
        requireDoctor(d);
        if (findPatient(p.getId()) == null) throw new IllegalArgumentException("Not registered");
        if (waitingCount == MAX) throw new IllegalStateException("Waiting list is full");
        Appointment a = new Appointment(tokens.next(), p, d, now);
        waiting[waitingCount++] = a;
        return a;
    }
    /** Lowest priority number first; ties go to the lower token. Returns null if empty. */
    public Appointment callNext() {
        if (waitingCount == 0) return null;
        int best = 0;
        for (int i = 1; i < waitingCount; i++) {
            int diff = waiting[i].getPatient().calculatePriority()
                     - waiting[best].getPatient().calculatePriority();
            if (diff < 0 || (diff == 0 && waiting[i].getToken() < waiting[best].getToken())) {
                best = i;
            }
        }
        Appointment chosen = waiting[best];
        System.arraycopy(waiting, best + 1, waiting, best, waitingCount - best - 1);
        waiting[--waitingCount] = null;              // drop the stale reference
        return chosen;
    }
    public Bill generateBill(Appointment a) {
        for (int i = 0; i < billCount; i++) {
            if (bills[i].getAppointment() == a) {
                throw new IllegalStateException("Token " + a.getToken() + " already billed");
            }
        }
        Bill b = new Bill(a, feePolicy.calculateFee(a));
        bills[billCount++] = b;
        return b;
    }
    public String dailySummary() {
        BigDecimal billed = BigDecimal.ZERO, collected = BigDecimal.ZERO;
        int tele = 0;
        for (int i = 0; i < billCount; i++) {
            billed = billed.add(bills[i].getAmount());
            if (bills[i].getStatus() == PaymentStatus.PAID) {
                collected = collected.add(bills[i].getAmount());
            }
            if (bills[i].getAppointment().getMode() == ConsultationMode.TELE) tele++;
        }
        return "Branch " + code + " " + date + " | registered=" + patientCount
             + " waiting=" + waitingCount + " bills=" + billCount + " tele=" + tele
             + " billed=Rs " + billed.setScale(2) + " collected=Rs " + collected.setScale(2);
    }
    private int requireDoctor(Doctor d) {
        int row = d == null ? -1 : indexOf(d);
        if (row < 0) throw new IllegalArgumentException("Unknown doctor");
        return row;
    }
}
