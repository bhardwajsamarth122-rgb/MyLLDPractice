package DesignPattern.decoratorDesignPattern.toping;

import DesignPattern.decoratorDesignPattern.pizza.Pizza;

public class Onion extends ToppingsDecorator{

    public Onion(Pizza pizza) {
        super(pizza);
    }


    @Override
    public double getPrize() {
        return pizza.getPrize() + 40;
    }

    @Override
    public void getDesc() {
        pizza.getDesc();
        System.out.print("+ Onion " );
    }
}
