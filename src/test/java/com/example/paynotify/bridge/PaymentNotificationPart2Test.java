package com.example.paynotify.bridge;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PaymentNotificationPart2Test {

    @Test
    void bitcoin_toEmail_formatsAndDelivers() {
        RecordingChannel channel = new RecordingChannel();

        PaymentInfo info = new PaymentInfo(
                "ORD-5101", "Frank Yoo", new BigDecimal("0.0017"), "BTC", "frank@example.com");

        PaymentNotification btc =
                new BitcoinPaymentNotification(channel, "0xB1TC01N-TX-EMAIL", "bc1q...7z1");

        btc.send(info);

        RecordingChannel.Delivery d = channel.last();
        assertNotNull(d);
        assertEquals("frank@example.com", d.getRecipient());
        assertEquals("Payment Received (Bitcoin)", d.getTitle());

        String body = d.getBody();
        assertAll("body",
                () -> assertTrue(body.contains("Hi Frank Yoo")),
                () -> assertTrue(body.contains("Order ORD-5101")),
                () -> assertTrue(body.contains("Amount: 0.0017 BTC")),
                () -> assertTrue(body.contains("Wallet: bc1q...7z1")),
                () -> assertTrue(body.contains("TxID: 0xB1TC01N-TX-EMAIL"))
        );
    }

    @Test
    void bitcoin_toSms_formatsAndDelivers() {
        RecordingChannel channel = new RecordingChannel();

        PaymentInfo info = new PaymentInfo(
                "ORD-5102", "Grace Lin", new BigDecimal("0.0031"), "BTC", "+1-415-555-0300");

        PaymentNotification btc =
                new BitcoinPaymentNotification(channel, "0xB1TC01N-TX-SMS", "bc1q...a5m");

        btc.send(info);

        RecordingChannel.Delivery d = channel.last();
        assertNotNull(d);
        assertEquals("+1-415-555-0300", d.getRecipient());
        assertEquals("Payment Received (Bitcoin)", d.getTitle());

        String body = d.getBody();
        assertAll("body",
                () -> assertTrue(body.contains("Hi Grace Lin")),
                () -> assertTrue(body.contains("Order ORD-5102")),
                () -> assertTrue(body.contains("Amount: 0.0031 BTC")),
                () -> assertTrue(body.contains("Wallet: bc1q...a5m")),
                () -> assertTrue(body.contains("TxID: 0xB1TC01N-TX-SMS"))
        );
    }
}
