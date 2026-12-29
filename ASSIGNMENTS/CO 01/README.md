# CSA0907 Java Programming - Assignment 1 (CO1)
Student: Lakshana K | Register No: 192524433 | Course: CSA0907 Java Programming

Community Health-Centre Appointment and Queue Management System. Needs Java 17 or later.

## Run the application
    javac -d out $(find src -name "*.java")
    java -cp out com.healthcentre.app.Main Q10/patients.csv

## Run the tests
    javac -cp out -d out Q10/TestRunner.java
    java -cp out TestRunner

## Run a question demo (example: Q7)
    javac -cp out -d out Q7/Q7.java
    java -cp out Q7

Q2 to Q9 take no input files; their sample data is in the source. Shared classes are in `src/`.

## Results
| Question | Result |
|---|---|
| Q1 | Inputs, outputs, classes and rules identified |
| Q2 | Data types, jagged arrays and overflow risk demonstrated |
| Q3 | Free slot and next patient logic handles empty and full cases |
| Q4 | Valid objects created; negative bill amount rejected |
| Q5 | Separate token sequence per branch shown |
| Q6 | Constructors run from Person to Patient to EmergencyPatient |
| Q7 | Priorities resolved at run time; duplicate ID detected |
| Q8 | One patient used through two interfaces |
| Q9 | Invalid input rejected with state unchanged |
| Q10 | 24/24 tests passed |
