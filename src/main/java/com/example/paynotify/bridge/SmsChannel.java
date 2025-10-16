package com.example.paynotify.bridge;

public class SmsChannel implements Channel {
    @Override
    public void deliver(String title, String body, String recipient) {
        System.out.println("[SMS]");
        System.out.println("To: " + recipient);
        System.out.println("Message: " + title + " - " + body);
        System.out.println();
    }
}
