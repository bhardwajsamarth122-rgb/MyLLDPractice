package DesignPattern.BridgeDesignPattern;

import DesignPattern.BridgeDesignPattern.channel.Email;
import DesignPattern.BridgeDesignPattern.channel.NotificationChannel;
import DesignPattern.BridgeDesignPattern.channel.SMS;
import DesignPattern.BridgeDesignPattern.channel.WhatsApp;
import DesignPattern.BridgeDesignPattern.events.NotificationEvent;
import DesignPattern.BridgeDesignPattern.events.OrderConfirmed;
import DesignPattern.BridgeDesignPattern.events.PaymentFailed;
import DesignPattern.BridgeDesignPattern.user.Recipient;

public class Main {
    public static void main(String[] args) {
        Recipient recipient = new Recipient("student@example.com", "9876543210");

        NotificationChannel email = new Email();
        NotificationChannel sms = new SMS();

        NotificationEvent orderEmail = new OrderConfirmed(email, "ORD101");
        NotificationEvent orderSMS = new OrderConfirmed(sms, "ORD101");
        NotificationEvent paymentEmail = new PaymentFailed(email, "TXN501");
        NotificationEvent paymentSMS = new PaymentFailed(sms, "TXN501");

        orderEmail.send(recipient);
        System.out.println();
        orderSMS.send(recipient);
        System.out.println();
        paymentEmail.send(recipient);
        System.out.println();
        paymentSMS.send(recipient);

        // Adding a new channel requires no changes to existing notification types.
        System.out.println();
        NotificationEvent orderWhatsApp =
                new OrderConfirmed(new WhatsApp(), "ORD102");
        orderWhatsApp.send(recipient);
    }
}
