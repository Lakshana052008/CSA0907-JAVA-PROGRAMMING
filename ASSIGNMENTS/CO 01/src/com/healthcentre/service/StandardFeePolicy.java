package com.healthcentre.service;
import com.healthcentre.model.Appointment;
import java.math.BigDecimal;
public class StandardFeePolicy implements FeePolicy {
    @Override
    public BigDecimal calculateFee(Appointment a) {
        return a.getDoctor().getFee();
    }
}
