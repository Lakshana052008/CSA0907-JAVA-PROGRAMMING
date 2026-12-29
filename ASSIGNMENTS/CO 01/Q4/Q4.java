import com.healthcentre.model.*;
import java.math.BigDecimal;
import java.time.*;
public class Q4 {
    public static void main(String[] args) {
        Patient p = new AppointmentPatient("P02", "Lakshmi Devi", 67);
        Doctor d = new Doctor("D1", "Dr. Meena", 45, "General Medicine", new BigDecimal("300"),
                new LocalTime[]{LocalTime.of(9, 0)});
        Appointment a = new Appointment(1, p, d, LocalDateTime.of(2027, 1, 4, 9, 0));
        Bill b = new Bill(a, d.getFee());
        System.out.println(p);
        System.out.println("Token " + a.getToken() + " " + a.getMode() + " at " + a.getTime());
        System.out.println("Bill Rs " + b.getAmount() + " " + b.getStatus());
        try {
            new Bill(a, new BigDecimal("-1"));
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
