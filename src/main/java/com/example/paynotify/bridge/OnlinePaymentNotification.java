package com.example.paynotify.bridge;

public class OnlinePaymentNotification extends PaymentNotification {

    public enum Method {
        CREDIT_CARD, PAYPAL
    }

    private final Method method;
    private final String maskedAccount; // e.g., ****-****-****-1234 or PayPal email

    public OnlinePaymentNotification(Channel channel, Method method, String maskedAccount) {
        super(channel);
        this.method = method;
        this.maskedAccount = maskedAccount;
    }

    @Override
    protected String buildTitle(PaymentInfo info) {
        return "Payment Received (Online)";
    }

    @Override
    protected String buildBody(PaymentInfo info) {
        String via = (method == Method.CREDIT_CARD) ? "Credit Card" : "PayPal";
        return String.format(
                "Hi %s,\n" +
                        "We received your online payment for Order %s.\n" +
                        "Amount: %s %s\n" +
                        "Method: %s (%s)\n" +
                        "Thank you for shopping with us!",
                info.getCustomerName(),
                info.getOrderId(),
                info.getAmount().toPlainString(),
                info.getCurrency(),
                via,
                maskedAccount
        );
    }
}
