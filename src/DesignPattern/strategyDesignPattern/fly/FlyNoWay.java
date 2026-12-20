package DesignPattern.strategyDesignPattern.fly;
// Strategy Design Pattern

public class FlyNoWay implements FlyStrategy{
    @Override
    public void fly() {
        System.out.println("Cannot fly!");
    }
}
