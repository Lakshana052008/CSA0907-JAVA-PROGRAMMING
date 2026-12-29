package com.healthcentre.model;
public class WalkInPatient extends Patient {
    public WalkInPatient(String id, String name, int age) {
        super(id, name, age);
    }
    @Override
    public String category() { return "WALKIN"; }
}
