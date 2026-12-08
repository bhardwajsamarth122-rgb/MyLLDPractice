package DesignPattern.decoratorDesignPattern.pizza;

public class FarmHousePizza implements Pizza{

    @Override
    public double getPrize() {
        return 399;
    }

    @Override
    public void getDesc() {
        System.out.print("Farmhouse Pizza ");
    }
}
