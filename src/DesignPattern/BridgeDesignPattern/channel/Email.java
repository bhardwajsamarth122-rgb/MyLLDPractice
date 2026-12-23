package DesignPattern.BridgeDesignPattern.channel;

import DesignPattern.BridgeDesignPattern.user.Recipient;

public class Email implements NotificationChannel{
    @Override
    public void send(Recipient recipient, String message) {
        System.out.println("Mail has been sent to : " + recipient.getEmail()
                + "\n"
                + "Message : " + message);
    }
}
