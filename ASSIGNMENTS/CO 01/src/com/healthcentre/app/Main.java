package com.healthcentre.app;
import com.healthcentre.model.*;
import com.healthcentre.service.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
public class Main {
    public static void main(String[] args) throws IOException {
        LocalDate day = LocalDate.of(2027, 1, 4);
        Branch branch = new Branch("CHC-A", day, new ExtendedFeePolicy());
        Doctor gp = new Doctor("D1", "Dr. Meena", 45, "General Medicine", new BigDecimal("300"),
                new LocalTime[]{LocalTime.of(9, 0), LocalTime.of(9, 20), LocalTime.of(9, 40)});
        Doctor ortho = new Doctor("D2", "Dr. Arun", 50, "Orthopaedics", new BigDecimal("450"),
                new LocalTime[]{LocalTime.of(10, 0), LocalTime.of(10, 30)});
        branch.addDoctor(gp);
        branch.addDoctor(ortho);
        System.out.println("== Registration ==");
        for (String line : Files.readAllLines(Path.of(args[0]))) {
            if (line.startsWith("id,") || line.isBlank()) continue;
            try {
                Patient p = PatientFactory.fromCsv(line);
                branch.register(p);
                System.out.println("OK       " + p);
            } catch (IllegalArgumentException e) {
                System.out.println("REJECTED " + line + " -> " + e.getMessage());
            }
        }
        System.out.println("\n== Token allocation ==");
        show(branch.book(branch.findPatient("P01"), gp));
        show(branch.book(branch.findPatient("P02"), gp));
        show(branch.book(branch.findPatient("P03"), gp));
        show(branch.book(branch.findPatient("P05"), ortho, 0, ConsultationMode.TELE));
        try {
            branch.book(branch.findPatient("P06"), gp);
        } catch (IllegalStateException e) {
            System.out.println("P06: " + e.getMessage());
        }
        show(branch.admitEmergency((EmergencyPatient) branch.findPatient("P04"), gp,
                LocalDateTime.of(day, LocalTime.of(9, 5))));
        System.out.println("\n== Queue and billing ==");
        Appointment a;
        while ((a = branch.callNext()) != null) {
            Bill bill = branch.generateBill(a);
            if (a.getToken() != 2) bill.pay();           // one bill left pending
            System.out.println("Token " + a.getToken() + " " + a.getPatient().getName()
                    + " priority=" + a.getPatient().calculatePriority()
                    + " Rs " + bill.getAmount() + " " + bill.getStatus());
        }
        System.out.println("\n== Daily summary ==\n" + branch.dailySummary());
    }
    private static void show(Appointment a) {
        System.out.println("Token " + a.getToken() + " -> " + a.getPatient().getName() + " with "
                + a.getDoctor().getName() + " at " + a.getTime().toLocalTime() + " " + a.getMode());
    }
}
