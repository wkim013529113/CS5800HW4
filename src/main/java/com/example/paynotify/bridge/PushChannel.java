package com.example.paynotify.bridge;

public class PushChannel implements Channel {
    @Override
    public void deliver(String title, String body, String recipient) {
        System.out.println("[PUSH]");
        System.out.println("Device/User: " + recipient);
        System.out.println("Title: " + title);
        System.out.println("Body: " + body);
        System.out.println();
    }
}
