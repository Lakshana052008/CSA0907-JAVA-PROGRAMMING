# CSA0907 Java Programming - Assignment 1 (CO1)
Lakshana K | 192524433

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
