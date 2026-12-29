import com.healthcentre.model.*;
import com.healthcentre.service.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.function.Supplier;
public class TestRunner {
    static int passed, total;
    static final LocalDate DAY = LocalDate.of(2027, 1, 4);
    static void check(String id, String type, String name, String expected, Supplier<Object> test) {
        String actual;
        try {
            actual = String.valueOf(test.get());
        } catch (RuntimeException e) {
            actual = e.getClass().getSimpleName();
        }
        total++;
        boolean ok = expected.equals(actual);
        if (ok) passed++;
        System.out.println(String.join("|", id, type, name, expected, actual, ok ? "PASS" : "FAIL"));
    }
    static Doctor doctor(int slotCount) {
        LocalTime[] s = new LocalTime[slotCount];
        for (int i = 0; i < slotCount; i++) s[i] = LocalTime.of(9, 0).plusMinutes(20L * i);
        return new Doctor("D1", "Dr. Meena", 45, "GM", new BigDecimal("300"), s);
    }
    static Branch branch(Doctor d, Patient... ps) {
        Branch b = new Branch("T", DAY, new ExtendedFeePolicy());
        b.addDoctor(d);
        for (Patient p : ps) b.register(p);
        return b;
    }
    static Object fee(ConsultationMode mode, boolean subsidy) {
        Doctor d = doctor(1);
        Patient p = new AppointmentPatient("P1", "A", 30);
        p.setSubsidyEligible(subsidy);
        Branch b = branch(d, p);
        return b.generateBill(b.book(p, d, 0, mode)).getAmount();
    }
    static Patient walk(int age) { return new WalkInPatient("P1", "A", age); }
    public static void main(String[] args) {
        check("T01", "Normal", "Register walk-in age 34", "34", () -> walk(34).getAge());
        check("T02", "Boundary", "Age 0", "0", () -> walk(0).getAge());
        check("T03", "Boundary", "Age 120", "120", () -> walk(120).getAge());
        check("T04", "Invalid", "Age 121", "IllegalArgumentException", () -> walk(121).getAge());
        check("T05", "Invalid", "Age -1", "IllegalArgumentException", () -> walk(-1).getAge());
        check("T06", "Invalid", "Blank patient ID", "IllegalArgumentException",
                () -> new WalkInPatient(" ", "A", 3));
        check("T07", "Boundary", "Age 59 priority", "4", () -> walk(59).calculatePriority());
        check("T08", "Boundary", "Age 60 priority", "2", () -> walk(60).calculatePriority());
        check("T09", "Normal", "Emergency priority", "1",
                () -> new EmergencyPatient("E", "E", 20).calculatePriority());
        check("T10", "Invalid", "Duplicate patient ID", "IllegalArgumentException",
                () -> branch(doctor(1), walk(20), walk(30)));
        check("T11", "Normal", "First token", "1", () -> {
            Doctor d = doctor(2);
            Patient p = walk(20);
            return branch(d, p).book(p, d).getToken();
        });
        check("T12", "Boundary", "No slot left", "IllegalStateException", () -> {
            Doctor d = doctor(1);
            Patient p = walk(20), q = new WalkInPatient("P2", "B", 20);
            Branch b = branch(d, p, q);
            b.book(p, d);
            return b.book(q, d);
        });
        check("T13", "Invalid", "Slot index out of range", "IllegalArgumentException", () -> {
            Doctor d = doctor(1);
            Patient p = walk(20);
            return branch(d, p).book(p, d, 1, ConsultationMode.IN_PERSON);
        });
        check("T14", "Boundary", "Empty queue", "null", () -> branch(doctor(1)).callNext());
        check("T15", "Normal", "Emergency before senior and walk-in", "E,S,W", () -> {
            Doctor d = doctor(3);
            Patient w = new WalkInPatient("W", "W", 20), s = new WalkInPatient("S", "S", 70);
            EmergencyPatient e = new EmergencyPatient("E", "E", 30);
            Branch b = branch(d, w, s, e);
            b.book(w, d);
            b.book(s, d);
            b.admitEmergency(e, d, DAY.atTime(9, 5));
            String order = "";
            for (int i = 0; i < 3; i++) {
                order += (i > 0 ? "," : "") + b.callNext().getPatient().getName();
            }
            return order;
        });
        check("T16", "Invalid", "Negative doctor fee", "IllegalArgumentException", () -> {
            doctor(1).setFee(new BigDecimal("-1"));
            return "accepted";
        });
        check("T17", "Normal", "In-person standard fee", "300.00",
                () -> fee(ConsultationMode.IN_PERSON, false));
        check("T18", "Invalid", "Pay a bill twice", "IllegalStateException", () -> {
            Doctor d = doctor(1);
            Patient p = walk(20);
            Branch b = branch(d, p);
            Bill bill = b.generateBill(b.book(p, d));
            bill.pay();
            bill.pay();
            return "accepted";
        });
        check("T19", "Invalid", "Bill same visit twice", "IllegalStateException", () -> {
            Doctor d = doctor(1);
            Patient p = walk(20);
            Branch b = branch(d, p);
            Appointment a = b.book(p, d);
            b.generateBill(a);
            return b.generateBill(a);
        });
        check("T20", "New req.", "Tele fee (80%)", "240.00",
                () -> fee(ConsultationMode.TELE, false));
        check("T21", "New req.", "Subsidised in person (50%)", "150.00",
                () -> fee(ConsultationMode.IN_PERSON, true));
        check("T22", "New req.", "Subsidised tele", "120.00",
                () -> fee(ConsultationMode.TELE, true));
        check("T23", "New req.", "Emergency tele refused", "IllegalArgumentException", () -> {
            Doctor d = doctor(1);
            EmergencyPatient e = new EmergencyPatient("E", "E", 30);
            return branch(d, e).book(e, d, 0, ConsultationMode.TELE);
        });
        check("T24", "Invalid", "Same patient, two doctors, same time", "IllegalStateException", () -> {
            Doctor d = doctor(1);
            Doctor other = new Doctor("D2", "Dr. Arun", 50, "Ortho", new BigDecimal("450"),
                    new LocalTime[]{LocalTime.of(9, 0)});
            Patient p = walk(20);
            Branch b = branch(d, p);
            b.addDoctor(other);
            b.book(p, d);
            return b.book(p, other);
        });
        System.out.println("TOTAL " + passed + "/" + total + " passed");
        if (passed != total) System.exit(1);
    }
}
