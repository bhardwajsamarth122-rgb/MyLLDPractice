package DesignPattern.BridgeDesignPattern.events;

import DesignPattern.BridgeDesignPattern.channel.NotificationChannel;
import DesignPattern.BridgeDesignPattern.user.Recipient;

public abstract class NotificationEvent{
    protected final NotificationChannel channel;

    public NotificationEvent(NotificationChannel channel) {
        this.channel = channel;
    }
    public abstract void send(Recipient recipient);

}
