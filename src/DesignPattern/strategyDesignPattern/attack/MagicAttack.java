package DesignPattern.strategyDesignPattern.attack;

public class MagicAttack implements AttackStrategy{
    @Override
    public void attack() {
        System.out.println("Casts a fireball!");
    }
}
