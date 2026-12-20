package DesignPattern.strategyDesignPattern.fly;
// Strategy Design Pattern

public class FlyWithJet implements FlyStrategy{
    @Override
    public void fly() {
        System.out.println("Flying using jetpacks!");
    }
}
