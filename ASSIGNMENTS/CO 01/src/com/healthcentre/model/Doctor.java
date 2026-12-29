package com.healthcentre.model;
import java.math.BigDecimal;
import java.time.LocalTime;
public class Doctor extends Person {
    private final String specialisation;
    private BigDecimal fee;
    private final LocalTime[] slots;
    public Doctor(String id, String name, int age, String specialisation,
                  BigDecimal fee, LocalTime[] slots) {
        super(id, name, age);
        this.specialisation = requireText(specialisation, "Specialisation");
        setFee(fee);
        if (slots == null || slots.length == 0) {
            throw new IllegalArgumentException("A doctor needs at least one slot");
        }
        this.slots = slots.clone();                  // defensive copy
    }
    public String getSpecialisation() { return specialisation; }
    public BigDecimal getFee() { return fee; }
    public int getSlotCount() { return slots.length; }
    public LocalTime getSlot(int index) { return slots[index]; }
    public final void setFee(BigDecimal fee) {
        if (fee == null || fee.signum() < 0) {
            throw new IllegalArgumentException("Fee must not be negative");
        }
        this.fee = fee;
    }
}
