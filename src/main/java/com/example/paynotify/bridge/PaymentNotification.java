package com.example.paynotify.bridge;

public abstract class PaymentNotification {
    protected final Channel channel;

    protected PaymentNotification(Channel channel) {
        this.channel = channel;
    }

    // Template method: subclasses format title/body; base handles delivery
    public final void send(PaymentInfo info) {
        String title = buildTitle(info);
        String body  = buildBody(info);
        channel.deliver(title, body, info.getRecipient());
    }

    protected abstract String buildTitle(PaymentInfo info);
    protected abstract String buildBody(PaymentInfo info);
}
