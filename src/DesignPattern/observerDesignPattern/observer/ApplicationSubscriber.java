package DesignPattern.observerDesignPattern.observer;

import DesignPattern.observerDesignPattern.subject.Product;

public class ApplicationSubscriber implements Observer{
    private final String username;

    public ApplicationSubscriber(String username) {
        this.username = username;
    }

    @Override
    public void update(Product product) {
        System.out.println("App notification sent to " + username + ": "
                + product.getName() + " is back in stock!");
    }
}
