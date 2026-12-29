public class Q6 {
    static class Person {
        Person() { System.out.println("1. Person constructor"); }
    }
    static class Patient extends Person {
        Patient() { super(); System.out.println("2. Patient constructor"); }
    }
    static class EmergencyPatient extends Patient {
        EmergencyPatient() { super(); System.out.println("3. EmergencyPatient constructor"); }
    }
    public static void main(String[] args) {
        new EmergencyPatient();
    }
}
