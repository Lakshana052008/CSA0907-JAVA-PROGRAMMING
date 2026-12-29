package com.healthcentre.service;
import com.healthcentre.model.Appointment;
import java.math.BigDecimal;
public interface FeePolicy {
    BigDecimal calculateFee(Appointment appointment);
}
