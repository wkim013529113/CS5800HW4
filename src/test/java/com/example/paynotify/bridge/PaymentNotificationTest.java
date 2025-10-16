package com.example.paynotify.bridge;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PaymentNotificationTest {

    private RecordingChannel channel;

    @BeforeEach
    void setUp() {
        channel = new RecordingChannel();
    }

    @Test
    void onlineCreditCard_toEmail_formatsAndDelivers() {
        // Arrange
        PaymentInfo info = new PaymentInfo(
                "ORD-2001", "Alice Kim", new BigDecimal("129.99"), "USD", "alice@example.com");

        PaymentNotification notification =
                new OnlinePaymentNotification(channel, OnlinePaymentNotification.Method.CREDIT_CARD, "**** **** **** 1234");

        // Act
        notification.send(info);

        // Assert
        RecordingChannel.Delivery sent = channel.last();
        assertNotNull(sent);

        assertEquals("alice@example.com", sent.getRecipient());
        assertEquals("Payment Received (Online)", sent.getTitle());

        String body = sent.getBody();
        assertAll("body contents",
                () -> assertTrue(body.contains("Hi Alice Kim")),
                () -> assertTrue(body.contains("Order ORD-2001")),
                () -> assertTrue(body.contains("Amount: 129.99 USD")),
                () -> assertTrue(body.contains("Method: Credit Card")),
                () -> assertTrue(body.contains("**** **** **** 1234"))
        );
    }

    @Test
    void onlinePaypal_toSms_formatsAndDelivers() {
        // Arrange
        PaymentInfo info = new PaymentInfo(
                "ORD-2002", "Bob Lee", new BigDecimal("59.49"), "USD", "+1-714-555-0100");

        PaymentNotification notification =
                new OnlinePaymentNotification(channel, OnlinePaymentNotification.Method.PAYPAL, "paypal: bob@paypal");

        // Act
        notification.send(info);

        // Assert
        RecordingChannel.Delivery sent = channel.last();
        assertNotNull(sent);

        assertEquals("+1-714-555-0100", sent.getRecipient());
        assertEquals("Payment Received (Online)", sent.getTitle());

        String body = sent.getBody();
        assertAll("body contents",
                () -> assertTrue(body.contains("Hi Bob Lee")),
                () -> assertTrue(body.contains("Order ORD-2002")),
                () -> assertTrue(body.contains("Amount: 59.49 USD")),
                () -> assertTrue(body.contains("Method: PayPal")),
                () -> assertTrue(body.contains("paypal: bob@paypal"))
        );
    }

    @Test
    void cashOnDelivery_toEmail_formatsAndDelivers() {
        // Arrange
        PaymentInfo info = new PaymentInfo(
                "ORD-2003", "Cathy Park", new BigDecimal("39.90"), "USD", "cathy@example.com");

        PaymentNotification notification = new CashOnDeliveryPayment(channel);

        // Act
        notification.send(info);

        // Assert
        RecordingChannel.Delivery sent = channel.last();
        assertNotNull(sent);

        assertEquals("cathy@example.com", sent.getRecipient());
        assertEquals("Cash on Delivery Confirmed", sent.getTitle());

        String body = sent.getBody();

        // Helpful on failure
        assertAll("body contents (was: \n" + body + "\n)",
                () -> assertTrue(body.contains("Hi Cathy Park")),
                () -> assertTrue(body.contains("Order ORD-2003")),
                () -> assertTrue(body.contains("Amount Due at Delivery: 39.90")),  // currency may vary
                () -> assertTrue(body.toLowerCase().contains("please prepare exact change")) // case-insensitive, extra words ok
        );
    }


    @Test
    void bridge_allows_swapping_channels_without_changing_payment_types() {
        // Arrange: Same payment abstraction, two different channels
        PaymentInfo infoEmail = new PaymentInfo(
                "ORD-3001", "Dana", new BigDecimal("10.00"), "USD", "dana@example.com");
        PaymentInfo infoSms = new PaymentInfo(
                "ORD-3002", "Eli", new BigDecimal("20.00"), "USD", "+1-310-555-0200");

        OnlinePaymentNotification onlineCC_viaEmail =
                new OnlinePaymentNotification(channel, OnlinePaymentNotification.Method.CREDIT_CARD, "**** **** **** 4242");
        OnlinePaymentNotification onlineCC_viaSms =
                new OnlinePaymentNotification(channel, OnlinePaymentNotification.Method.CREDIT_CARD, "**** **** **** 4242");

        // Act
        onlineCC_viaEmail.send(infoEmail);
        RecordingChannel.Delivery emailDelivery = channel.last();

        onlineCC_viaSms.send(infoSms);
        RecordingChannel.Delivery smsDelivery = channel.last();

        // Assert
        assertNotEquals(emailDelivery.getRecipient(), smsDelivery.getRecipient(), "Recipients differ by channel use");
        assertTrue(emailDelivery.getBody().contains("Order ORD-3001"));
        assertTrue(smsDelivery.getBody().contains("Order ORD-3002"));
        assertEquals("Payment Received (Online)", emailDelivery.getTitle());
        assertEquals("Payment Received (Online)", smsDelivery.getTitle());
    }

    @Test
    void bridge_bitcoin_example_also_works() {
        // Arrange
        PaymentInfo info = new PaymentInfo(
                "ORD-4001", "Eunji Han", new BigDecimal("0.0025"), "BTC", "user:ejhan-device-42");

        PaymentNotification btc =
                new BitcoinPaymentNotification(channel, "0xABCDEF1234...", "bc1q...9k2");

        // Act
        btc.send(info);

        // Assert
        RecordingChannel.Delivery sent = channel.last();
        assertNotNull(sent);
        assertEquals("Payment Received (Bitcoin)", sent.getTitle());

        String body = sent.getBody();
        assertAll("body contents",
                () -> assertTrue(body.contains("Hi Eunji Han")),
                () -> assertTrue(body.contains("Order ORD-4001")),
                () -> assertTrue(body.contains("Amount: 0.0025 BTC")),
                () -> assertTrue(body.contains("Wallet: bc1q...9k2")),
                () -> assertTrue(body.contains("TxID: 0xABCDEF1234..."))
        );
    }
}
