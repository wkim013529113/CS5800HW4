package com.example.paynotify.bridge;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PaymentNotificationPart3Test {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream captured;

    private void startCapture() {
        captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured));
    }

    @AfterEach
    void restoreOut() {
        System.setOut(originalOut);
    }

    @Test
    void onlineCreditCard_toPush_printsExpectedPushOutput() {
        startCapture();

        Channel push = new PushChannel();
        PaymentNotification online =
                new OnlinePaymentNotification(push, OnlinePaymentNotification.Method.CREDIT_CARD, "**** **** **** 9876");

        PaymentInfo info = new PaymentInfo(
                "ORD-5201", "Hank Park", new BigDecimal("74.25"), "USD", "user:hank-device-17");

        online.send(info);

        String out = captured.toString();

        assertAll("push output",
                () -> assertTrue(out.contains("[PUSH]")),
                () -> assertTrue(out.contains("Device/User: user:hank-device-17")),
                () -> assertTrue(out.contains("Title: Payment Received (Online)")),
                () -> assertTrue(out.contains("Hi Hank Park")),
                () -> assertTrue(out.contains("Order ORD-5201")),
                () -> assertTrue(out.contains("Amount: 74.25 USD")),
                () -> assertTrue(out.contains("Method: Credit Card")),
                () -> assertTrue(out.contains("**** **** **** 9876"))
        );
    }

    @Test
    void cashOnDelivery_toPush_printsExpectedPushOutput() {
        startCapture();

        Channel push = new PushChannel();
        PaymentNotification cod = new CashOnDeliveryPayment(push);

        PaymentInfo info = new PaymentInfo(
                "ORD-5202", "Ivy Choi", new BigDecimal("22.00"), "USD", "user:ivy-device-08");

        cod.send(info);

        String out = captured.toString();

        assertAll("push output",
                () -> assertTrue(out.contains("[PUSH]")),
                () -> assertTrue(out.contains("Device/User: user:ivy-device-08")),
                () -> assertTrue(out.contains("Title: Cash on Delivery Confirmed")),
                () -> assertTrue(out.contains("Hi Ivy Choi")),
                () -> assertTrue(out.contains("Order ORD-5202")),
                () -> assertTrue(out.contains("Amount Due at Delivery: 22.00 USD"))
        );
    }
}
