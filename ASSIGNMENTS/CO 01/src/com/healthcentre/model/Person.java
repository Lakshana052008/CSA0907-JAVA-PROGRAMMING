package com.healthcentre.model;
public abstract class Person {
    private final String id;          // identity never changes
    private String name;
    private int age;
    protected Person(String id, String name, int age) {
        this.id = requireText(id, "ID");
        setName(name);
        setAge(age);
    }
    protected static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value.trim();
    }
    public final String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public final void setName(String name) { this.name = requireText(name, "Name"); }
    public final void setAge(int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Age must be 0 to 120, got " + age);
        }
        this.age = age;
    }
    @Override
    public final boolean equals(Object other) {
        return this == other || (other instanceof Person p && id.equals(p.id));
    }
    @Override
    public final int hashCode() { return id.hashCode(); }
}
