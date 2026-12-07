package DesignPattern.observerDesignPattern.observer;

import DesignPattern.observerDesignPattern.subject.Product;

public interface Observer {
    public void update(Product product);
}
