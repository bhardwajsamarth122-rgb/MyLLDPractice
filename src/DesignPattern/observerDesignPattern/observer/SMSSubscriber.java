package DesignPattern.observerDesignPattern.observer;

import DesignPattern.observerDesignPattern.subject.Product;

public class SMSSubscriber implements Observer{
    private final String phone;

    public SMSSubscriber (String phone) {
        this.phone = phone;
    }
    @Override
    public void update(Product product) {
        System.out.println(
                "SMS sent to " + phone + " : " + product.getName() + " is back inn stock!"
        );
    }
}
