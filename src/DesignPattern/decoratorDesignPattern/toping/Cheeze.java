package DesignPattern.decoratorDesignPattern.toping;

import DesignPattern.decoratorDesignPattern.pizza.Pizza;

public class Cheeze extends ToppingsDecorator{

    public Cheeze(Pizza pizza) {
        super(pizza);
    }


    @Override
    public double getPrize() {
        return pizza.getPrize() + 90;
    }

    @Override
    public void getDesc() {
        pizza.getDesc();
        System.out.print("+ Cheeze ");
    }
}
