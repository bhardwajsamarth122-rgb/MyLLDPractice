package DesignPattern.BridgeDesignPattern.channel;

import DesignPattern.BridgeDesignPattern.user.Recipient;

public class SMS implements NotificationChannel{
    @Override
    public void send(Recipient recipient, String message) {
        System.out.println("SMS sent to : " + recipient.getPhone() + "\n"
        + "Message : " + message);
    }
}
