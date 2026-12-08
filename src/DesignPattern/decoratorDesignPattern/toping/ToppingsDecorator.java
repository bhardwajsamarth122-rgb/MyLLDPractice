package DesignPattern.decoratorDesignPattern.toping;

import DesignPattern.decoratorDesignPattern.pizza.Pizza;

public abstract class ToppingsDecorator implements Pizza{
    public Pizza pizza;

    public ToppingsDecorator(Pizza pizza) {
        this.pizza = pizza;
    }

}
