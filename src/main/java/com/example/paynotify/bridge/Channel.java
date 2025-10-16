package com.example.paynotify.bridge;

public interface Channel {
    void deliver(String title, String body, String recipient);
}
