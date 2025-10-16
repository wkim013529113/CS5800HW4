package com.example.paynotify.bridge;

import java.math.BigDecimal;

public class PaymentNotificationDriver {
    public static void main(String[] args) {
        // Channels
        Channel email = new EmailChannel();
        Channel sms   = new SmsChannel();
        Channel push  = new PushChannel();

        // Sample payment info (recipient field is reused across channels)
        PaymentInfo onlineToEmail = new PaymentInfo(
                "ORD-1001", "Alice Kim", new BigDecimal("129.99"), "USD", "alice@example.com");
        PaymentInfo onlineToSms = new PaymentInfo(
                "ORD-1002", "Bob Lee", new BigDecimal("59.49"), "USD", "+1-714-555-0100");
        PaymentInfo codToEmail = new PaymentInfo(
                "ORD-1003", "Cathy Park", new BigDecimal("39.90"), "USD", "cathy@example.com");
        PaymentInfo codToSms = new PaymentInfo(
                "ORD-1004", "David Cho", new BigDecimal("88.00"), "USD", "+1-310-555-0200");
        PaymentInfo btcToPush = new PaymentInfo(
                "ORD-1005", "Eunji Han", new BigDecimal("0.0025"), "BTC", "user:ejhan-device-42");
        // Part 2
        PaymentInfo btcToEmail = new PaymentInfo(
                "ORD-1006", "Frank Yoo", new BigDecimal("0.0017"), "BTC", "frank@example.com");
        PaymentInfo btcToSms = new PaymentInfo(
                "ORD-1007", "Grace Lin", new BigDecimal("0.0031"), "BTC", "+1-415-555-0300");

        // Part 3
        PaymentInfo onlineToPush = new PaymentInfo(
                "ORD-1008", "Hank Park", new BigDecimal("74.25"), "USD", "user:hank-device-17");
        PaymentInfo codToPush = new PaymentInfo(
                "ORD-1009", "Ivy Choi", new BigDecimal("22.00"), "USD", "user:ivy-device-08");

        // Scenarios:
        // 1) Online (Credit Card) → Email
        PaymentNotification onlineCreditEmail =
                new OnlinePaymentNotification(email, OnlinePaymentNotification.Method.CREDIT_CARD, "**** **** **** 1234");
        onlineCreditEmail.send(onlineToEmail);

        // 2) Online (PayPal) → SMS
        PaymentNotification onlinePaypalSms =
                new OnlinePaymentNotification(sms, OnlinePaymentNotification.Method.PAYPAL, "paypal: bob@paypal");
        onlinePaypalSms.send(onlineToSms);

        // 3) Cash on Delivery → Email
        PaymentNotification codEmail = new CashOnDeliveryPayment(email);
        codEmail.send(codToEmail);

        // 4) Cash on Delivery → SMS
        PaymentNotification codSms = new CashOnDeliveryPayment(sms);
        codSms.send(codToSms);

        // 5) Bitcoin → Push
        PaymentNotification btcPush = new BitcoinPaymentNotification(push, "0xABCDEF1234...", "bc1q...9k2");
        btcPush.send(btcToPush);

        // --- Part 2: Bitcoin → Email and Bitcoin → SMS ---
        PaymentNotification btcEmail =
                new BitcoinPaymentNotification(email, "0xB1TC01N-TX-EMAIL", "bc1q...7z1");
        btcEmail.send(btcToEmail);

        PaymentNotification btcSms =
                new BitcoinPaymentNotification(sms, "0xB1TC01N-TX-SMS", "bc1q...a5m");
        btcSms.send(btcToSms);

        // --- Part 3: PushChannel scenarios (two examples) ---
        PaymentNotification onlineCreditPush =
                new OnlinePaymentNotification(push, OnlinePaymentNotification.Method.CREDIT_CARD, "**** **** **** 9876");
        onlineCreditPush.send(onlineToPush);

        PaymentNotification codPush = new CashOnDeliveryPayment(push);
        codPush.send(codToPush);




    }
}
