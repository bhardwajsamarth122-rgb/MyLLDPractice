package DesignPattern.strategyDesignPattern;
// Strategy Design Pattern
import DesignPattern.strategyDesignPattern.attack.AttackStrategy;
import DesignPattern.strategyDesignPattern.fly.FlyStrategy;
import DesignPattern.strategyDesignPattern.type.CharacterTypeStrategy;

public class Player {
    private final String name;
    private  AttackStrategy attackStrategy;
    private  FlyStrategy flyStrategy;
    private  CharacterTypeStrategy characterTypeStrategy;

    public Player(String name, AttackStrategy attackStrategy,
                  FlyStrategy flyStrategy,
                  CharacterTypeStrategy characterTypeStrategy) {
        this.name = name;
        this.attackStrategy = attackStrategy;
        this.characterTypeStrategy = characterTypeStrategy;
        this.flyStrategy = flyStrategy;
    }

    public void setFlyStrategy(FlyStrategy flyStrategy) {
        this.flyStrategy = flyStrategy;
    }

    public void setAttackStrategy(AttackStrategy attackStrategy) {
        this.attackStrategy = attackStrategy;
    }

    public void setCharacterTypeStrategy(CharacterTypeStrategy characterTypeStrategy) {
        this.characterTypeStrategy = characterTypeStrategy;
    }

    public void showStatus() {
        System.out.println("Player : " + " | Type : " + characterTypeStrategy.getTypeName());
    }

    public void attack() {
        System.out.println(name + " attacks : ");
        attackStrategy.attack();
    }

    public void fly() {
        System.out.println(name + " attempts to fly : ");
        flyStrategy.fly();
    }
}
