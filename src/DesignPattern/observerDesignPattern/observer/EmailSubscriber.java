package DesignPattern.observerDesignPattern.observer;

import DesignPattern.observerDesignPattern.subject.Product;

public class EmailSubscriber implements Observer{

    private final String email;

    public EmailSubscriber(String email) {
        this.email = email;
    }

    @Override
    public void update(Product product) {
        System.out.println("Email sent to " + email + ": "
                + product.getName() + " is back in stock!");
    }
}
