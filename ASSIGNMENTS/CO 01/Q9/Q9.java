import com.healthcentre.model.*;
import com.healthcentre.service.*;
import java.math.BigDecimal;
import java.time.*;
public class Q9 {
    static void attempt(String label, Runnable r) {
        try {
            r.run();
            System.out.println(label + ": accepted");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(label + ": rejected - " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        LocalTime[] slots = {LocalTime.of(9, 0)};
        Doctor d = new Doctor("D1", "Dr. Meena", 45, "GM", new BigDecimal("300"), slots);
        Branch b = new Branch("CHC-A", LocalDate.of(2027, 1, 4), new StandardFeePolicy());
        Patient p = new WalkInPatient("P1", "Ravi", 34), q = new WalkInPatient("P2", "Kavya", 22);
        b.addDoctor(d);
        b.register(p);
        b.register(q);
        attempt("invalid age", () -> p.setAge(-5));
        attempt("blank ID", () -> new WalkInPatient("  ", "X", 20));
        attempt("negative fee", () -> d.setFee(new BigDecimal("-10")));
        attempt("first booking", () -> b.book(p, d));
        attempt("conflicting booking", () -> b.book(q, d, 0, ConsultationMode.IN_PERSON));
        System.out.println("state unchanged: age=" + p.getAge() + " fee=" + d.getFee());
    }
}
