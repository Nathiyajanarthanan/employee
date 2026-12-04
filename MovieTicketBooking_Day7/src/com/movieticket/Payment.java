package com.movieticket;

import java.util.UUID;

public class Payment {
    private final String id = UUID.randomUUID().toString();
    private final double amount;
    private final PaymentStatus status;

    public Payment(double amount, PaymentStatus status) {
        this.amount = amount;
        this.status = status;
    }

    public String getId() { return id; }
    public double getAmount() { return amount; }
    public PaymentStatus getStatus() { return status; }
}
