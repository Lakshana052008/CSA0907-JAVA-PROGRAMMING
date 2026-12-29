import com.healthcentre.model.*;
import java.util.HashSet;
public class Q7 {
    static String describe(Patient p) { return p.getName() + " -> " + p.calculatePriority(); }
    static String describe(Patient p, String desk) { return desk + ": " + describe(p); } // overload
    public static void main(String[] args) {
        Patient[] queue = {
            new WalkInPatient("P1", "Ravi", 34), new AppointmentPatient("P2", "Farhan", 29),
            new AppointmentPatient("P3", "Lakshmi", 67), new EmergencyPatient("P4", "Selvi", 52)
        };
        for (Patient p : queue) {                       // runtime polymorphism
            System.out.println(p.getClass().getSimpleName() + ": " + describe(p));
        }
        System.out.println(describe(queue[0], "Desk 1"));
        Patient again = new WalkInPatient("P1", "Ravi K", 34);
        HashSet<Patient> set = new HashSet<>();
        set.add(queue[0]);
        set.add(again);
        System.out.println("== " + (queue[0] == again) + ", equals " + queue[0].equals(again)
                + ", set size " + set.size());
    }
}
