package com.example.paynotify.bridge;

public class CashOnDeliveryPayment extends PaymentNotification {

    public CashOnDeliveryPayment(Channel channel) {
        super(channel);
    }

    @Override
    protected String buildTitle(PaymentInfo info) {
        return "Cash on Delivery Confirmed";
    }

    @Override
    protected String buildBody(PaymentInfo info) {
        return String.format(
                "Hi %s,\n" +
                        "Your Cash on Delivery payment for Order %s is confirmed.\n" +
                        "Amount Due at Delivery: %s %s\n" +
                        "Please prepare exact change.\n" +   // <-- tightened
                        "Thanks!",
                info.getCustomerName(),
                info.getOrderId(),
                info.getAmount().toPlainString(),
                info.getCurrency()
        );
    }

}
