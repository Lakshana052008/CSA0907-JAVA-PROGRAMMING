package com.healthcentre.model;
public abstract class Patient extends Person implements QueueEligible, Notifiable {
    private static int createdCount = 0;      // belongs to the class, not to one patient
    private boolean subsidyEligible;          // added for the new requirement
    protected Patient(String id, String name, int age) {
        super(id, name, age);                 // Person validates first
        createdCount++;                       // reached only if validation passed
    }
    public static int getCreatedCount() { return createdCount; }
    public abstract String category();
    /** Senior rule shared by all non-emergency patients. */
    @Override
    public int calculatePriority() {
        return QueueEligible.isSenior(getAge()) ? SENIOR : WALK_IN;
    }
    public boolean isSubsidyEligible() { return subsidyEligible; }
    public void setSubsidyEligible(boolean eligible) { this.subsidyEligible = eligible; }
    @Override
    public String toString() {
        return getId() + " " + getName() + " (" + getAge() + ", " + category() + ")";
    }
}
