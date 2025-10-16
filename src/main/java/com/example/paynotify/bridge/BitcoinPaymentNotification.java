package com.example.paynotify.bridge;

public class BitcoinPaymentNotification extends PaymentNotification {

    private final String txId;
    private final String walletShort; // masked wallet

    public BitcoinPaymentNotification(Channel channel, String txId, String walletShort) {
        super(channel);
        this.txId = txId;
        this.walletShort = walletShort;
    }

    @Override
    protected String buildTitle(PaymentInfo info) {
        return "Payment Received (Bitcoin)";
    }

    @Override
    protected String buildBody(PaymentInfo info) {
        return String.format(
                "Hi %s,\n" +
                        "We received your BTC payment for Order %s.\n" +
                        "Amount: %s %s\n" +
                        "Wallet: %s\n" +
                        "TxID: %s\n" +
                        "We will process your order shortly.",
                info.getCustomerName(),
                info.getOrderId(),
                info.getAmount().toPlainString(),
                info.getCurrency(),
                walletShort,
                txId
        );
    }
}
