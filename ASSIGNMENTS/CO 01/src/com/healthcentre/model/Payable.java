package com.healthcentre.model;
import java.math.BigDecimal;
public interface Payable {
    BigDecimal getAmount();
    PaymentStatus getStatus();
    void pay();
}
