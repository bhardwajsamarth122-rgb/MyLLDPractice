package DesignPattern.strategyDesignPattern.attack;
// Strategy Design Pattern

public class MagicAttack implements AttackStrategy{
    @Override
    public void attack() {
        System.out.println("Casts a fireball!");
    }
}
