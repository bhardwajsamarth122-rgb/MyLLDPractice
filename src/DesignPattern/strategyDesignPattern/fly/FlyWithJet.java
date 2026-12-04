package DesignPattern.strategyDesignPattern.fly;

public class FlyWithJet implements FlyStrategy{
    @Override
    public void fly() {
        System.out.println("Flying using jetpacks!");
    }
}
