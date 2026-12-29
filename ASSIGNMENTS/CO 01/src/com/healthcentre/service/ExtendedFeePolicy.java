package com.healthcentre.service;
import com.healthcentre.model.Appointment;
import com.healthcentre.model.ConsultationMode;
import java.math.BigDecimal;
/** New requirement: tele-consultation costs 80%; eligible patients then pay half. */
public class ExtendedFeePolicy extends StandardFeePolicy {
    private static final BigDecimal TELE_RATE = new BigDecimal("0.80");
    private static final BigDecimal SUBSIDY_RATE = new BigDecimal("0.50");
    @Override
    public BigDecimal calculateFee(Appointment a) {
        BigDecimal fee = super.calculateFee(a);
        if (a.getMode() == ConsultationMode.TELE) {
            fee = fee.multiply(TELE_RATE);
        }
        if (a.getPatient().isSubsidyEligible()) {
            fee = fee.multiply(SUBSIDY_RATE);
        }
        return fee;
    }
}
