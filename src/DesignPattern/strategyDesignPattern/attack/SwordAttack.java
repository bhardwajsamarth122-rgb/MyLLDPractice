package DesignPattern.strategyDesignPattern.attack;
// Strategy Design Pattern

public class SwordAttack implements AttackStrategy{
    @Override
    public void attack() {
        System.out.println("Swings a sword");
    }
}
