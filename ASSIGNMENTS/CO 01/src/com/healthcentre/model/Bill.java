package com.healthcentre.model;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class Bill implements Payable {
    private final Appointment appointment;
    private final BigDecimal amount;
    private PaymentStatus status = PaymentStatus.PENDING;
    public Bill(Appointment appointment, BigDecimal amount) {
        if (appointment == null || amount == null || amount.signum() < 0) {
            throw new IllegalArgumentException("Bill needs an appointment and amount >= 0");
        }
        this.appointment = appointment;
        this.amount = amount.setScale(2, RoundingMode.HALF_UP);
    }
    public Appointment getAppointment() { return appointment; }
    @Override
    public BigDecimal getAmount() { return amount; }
    @Override
    public PaymentStatus getStatus() { return status; }
    @Override
    public void pay() {
        if (status == PaymentStatus.PAID) {
            throw new IllegalStateException("Bill already paid");
        }
        status = PaymentStatus.PAID;
    }
}
