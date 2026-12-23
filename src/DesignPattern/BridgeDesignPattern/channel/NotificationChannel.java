package DesignPattern.BridgeDesignPattern.channel;

import DesignPattern.BridgeDesignPattern.user.Recipient;

public interface NotificationChannel {
    public void send(Recipient recipient, String message);
}
