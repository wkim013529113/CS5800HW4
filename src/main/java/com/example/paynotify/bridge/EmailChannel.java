package com.example.paynotify.bridge;

public class EmailChannel implements Channel {
    @Override
    public void deliver(String title, String body, String recipient) {
        System.out.println("[EMAIL]");
        System.out.println("To: " + recipient);
        System.out.println("Subject: " + title);
        System.out.println("Body: " + body);
        System.out.println();
    }
}
