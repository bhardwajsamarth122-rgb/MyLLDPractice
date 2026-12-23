package DesignPattern.BridgeDesignPattern.events;

import DesignPattern.BridgeDesignPattern.channel.NotificationChannel;
import DesignPattern.BridgeDesignPattern.user.Recipient;

public class PaymentFailed extends NotificationEvent{
    private final String transactionId;
    public PaymentFailed(NotificationChannel channel, String transactionId) {
        super(channel);
        this.transactionId = transactionId;
    }

    @Override
    public void send(Recipient recipient) {
        channel.send(recipient, "Payment failed for transaction " + transactionId + ". Please try again.");
    }
}
