package DesignPattern.BridgeDesignPattern.events;

import DesignPattern.BridgeDesignPattern.channel.NotificationChannel;
import DesignPattern.BridgeDesignPattern.user.Recipient;

public class OrderConfirmed extends NotificationEvent{
    private final String orderId;

    public OrderConfirmed(NotificationChannel channel, String orderId) {
        super(channel);
        this.orderId = orderId;
    }

    @Override
    public void send(Recipient recipient) {
        channel.send(
                recipient, "Your order " + orderId + " has been confirmed successfully."
        );
    }
}
