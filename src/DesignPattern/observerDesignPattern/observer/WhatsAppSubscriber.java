package DesignPattern.observerDesignPattern.observer;

import DesignPattern.observerDesignPattern.subject.Product;

public class WhatsAppSubscriber implements Observer{
    private final String phone;
    public WhatsAppSubscriber (String phone) {
        this.phone = phone;
    }
    @Override
    public void update(Product product) {
        System.out.println(
                "WhatsApp message is sent to : " + phone + " : " +
                        "Message : " + product.getName() + " is available now!"
        );

    }
}
