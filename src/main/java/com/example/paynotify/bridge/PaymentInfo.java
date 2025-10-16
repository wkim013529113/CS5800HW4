package com.example.paynotify.bridge;

import java.math.BigDecimal;
import java.util.Objects;

public class PaymentInfo {
    private final String orderId;
    private final String customerName;
    private final BigDecimal amount;
    private final String currency;
    private final String recipient; // email address, phone number, or push token

    public PaymentInfo(String orderId, String customerName, BigDecimal amount, String currency, String recipient) {
        this.orderId = Objects.requireNonNull(orderId);
        this.customerName = Objects.requireNonNull(customerName);
        this.amount = Objects.requireNonNull(amount);
        this.currency = Objects.requireNonNull(currency);
        this.recipient = Objects.requireNonNull(recipient);
    }

    public String getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public BigDecimal getAmount() { return amount; }
    public String getCurrency() { return currency; }
    public String getRecipient() { return recipient; }
}
