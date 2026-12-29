import com.healthcentre.model.*;
public class Q8 {
    public static void main(String[] args) {
        Patient p = new WalkInPatient("P1", "Ravi", 61);
        QueueEligible q = p;            // one object viewed through two interfaces
        Notifiable n = p;
        System.out.println("priority = " + q.calculatePriority());
        System.out.println(n.notification("your token is 7"));
        System.out.println("isSenior(59)=" + QueueEligible.isSenior(59)
                + " isSenior(60)=" + QueueEligible.isSenior(60));
    }
}
