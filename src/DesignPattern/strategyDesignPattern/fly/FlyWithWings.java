package DesignPattern.strategyDesignPattern.fly;
// Strategy Design Pattern

public class FlyWithWings implements FlyStrategy {
    @Override
    public void fly() {
        System.out.println("Flies using a wings!");
    }
}
