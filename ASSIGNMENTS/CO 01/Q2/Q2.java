import java.math.BigDecimal;
import java.time.LocalDateTime;
public class Q2 {
    public static void main(String[] args) {
        String[] doctors = {"Dr. Meena", "Dr. Arun", "Dr. Priya"};
        String[][] slots = {{"09:00", "09:20", "09:40"}, {"10:00", "10:30"}, {"14:00"}};  // jagged
        int[][] waitingTokens = {{1, 2, 3}, {4}, {}};
        for (int i = 0; i < doctors.length; i++) {
            System.out.println(doctors[i] + " slots=" + String.join(" ", slots[i])
                    + " waiting=" + java.util.Arrays.toString(waitingTokens[i]));
        }
        System.out.println("Parsed age      : " + Integer.parseInt("67"));
        System.out.println("Parsed time     : " + LocalDateTime.parse("2027-01-04T09:20"));
        System.out.println("Widening        : int 7 -> long " + (long) 7);
        System.out.println("Narrowing       : (int) 299.99 = " + (int) 299.99);
        System.out.println("double 0.1+0.2  : " + (0.1 + 0.2));
        System.out.println("BigDecimal      : " + new BigDecimal("0.1").add(new BigDecimal("0.2")));
        System.out.println("int overflow    : " + (Integer.MAX_VALUE + 1));
        try {
            Math.addExact(Integer.MAX_VALUE, 1);
        } catch (ArithmeticException e) {
            System.out.println("addExact        : " + e.getMessage());
        }
    }
}
