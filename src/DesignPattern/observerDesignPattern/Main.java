package DesignPattern.observerDesignPattern;

import DesignPattern.observerDesignPattern.observer.*;
import DesignPattern.observerDesignPattern.subject.Product;

public class Main {
    public static void main(String[] args) {
        Product iphone  = new Product("I-Phone 18");

        Observer Samarth = new EmailSubscriber("samarth234@gmail.com");
        Observer John = new SMSSubscriber("9917301226");
        Observer Julie = new ApplicationSubscriber("Julie123_iAm");

        iphone.subscribe(Samarth);
        iphone.subscribe(John);
        iphone.subscribe(Julie);

        System.out.println("--- First restock ---");
        iphone.setInStock(true);

        System.out.println("\n--- Already in stock (no notifications) ---");
        iphone.setInStock(true);

        System.out.println("\n--- Samarth unsubscribes ---");
        iphone.unsubscribe(Samarth);
        iphone.setInStock(false);

        System.out.println("\n--- Second restock ---");
        iphone.setInStock(true);

        // Extend the system without changing the Product class.
        System.out.println("\n--- Add a new WhatsApp subscriber ---");
        Observer neha = new WhatsAppSubscriber("9123456780");
        iphone.subscribe(neha);
        iphone.setInStock(false);

        System.out.println("\n--- Third restock ---");
        iphone.setInStock(true);

    }
}
