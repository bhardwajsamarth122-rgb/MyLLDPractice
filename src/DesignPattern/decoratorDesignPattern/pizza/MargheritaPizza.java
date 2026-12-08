package DesignPattern.decoratorDesignPattern.pizza;

public class MargheritaPizza implements Pizza {

    @Override
    public double getPrize() {
        return 350;
    }

    @Override
    public void getDesc() {
        System.out.print("Margherita Pizza ");
    }
}
