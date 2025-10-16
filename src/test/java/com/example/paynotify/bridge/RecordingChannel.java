package com.example.paynotify.bridge;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Test double for Channel that records all deliveries.
 */
public class RecordingChannel implements Channel {

    public static class Delivery {
        private final String title;
        private final String body;
        private final String recipient;

        public Delivery(String title, String body, String recipient) {
            this.title = title;
            this.body = body;
            this.recipient = recipient;
        }

        public String getTitle() { return title; }
        public String getBody() { return body; }
        public String getRecipient() { return recipient; }
    }

    private final List<Delivery> deliveries = new ArrayList<>();

    @Override
    public void deliver(String title, String body, String recipient) {
        deliveries.add(new Delivery(title, body, recipient));
    }

    public List<Delivery> getDeliveries() {
        return Collections.unmodifiableList(deliveries);
    }

    public Delivery last() {
        if (deliveries.isEmpty()) return null;
        return deliveries.get(deliveries.size() - 1);
    }

    public void clear() {
        deliveries.clear();
    }
}
