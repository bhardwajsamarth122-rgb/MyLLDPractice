package DesignPattern.strategyDesignPattern.attack;
// Strategy Design Pattern

public class BowAttack implements AttackStrategy{
    @Override
    public void attack() {
        System.out.println("Shoots an arrow!");
    }
}
