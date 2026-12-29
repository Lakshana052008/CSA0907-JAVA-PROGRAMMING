import com.healthcentre.model.*;
import com.healthcentre.service.TokenGenerator;
public class Q5 {
    static int sharedToken = 0;                    // the limitation: one value for all branches
    public static void main(String[] args) {
        System.out.println("static: branch A token " + (++sharedToken)
                + ", branch B token " + (++sharedToken));
        TokenGenerator a = new TokenGenerator(), b = new TokenGenerator();
        System.out.println("instance: branch A token " + a.next() + ", branch B token " + b.next());
        Patient first = new WalkInPatient("P1", "A", 20);
        Patient alias = first;                     // two references, one object
        new WalkInPatient("P2", "B", 30);          // unreachable at once: eligible for GC
        System.out.println("patients created (static) = " + Patient.getCreatedCount());
        first = null;
        System.out.println("still reachable through alias: " + alias);
        alias = null;                              // now the P1 object is eligible for GC
        System.out.println("count after dropping references = " + Patient.getCreatedCount());
    }
}
