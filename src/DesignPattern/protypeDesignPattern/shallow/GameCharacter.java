package DesignPattern.protypeDesignPattern.shallow;

import DesignPattern.protypeDesignPattern.Prototype;

public class GameCharacter implements Prototype<GameCharacter> {
    private String type;
    private int health;
    private int attackPower;
    private int speed;
    private int defence;

    public GameCharacter(String type, int health, int attackPower, int speed, int defence) {
        this.type = type;
        this.health = health;
        this.attackPower = attackPower;
        this.speed = speed;
        this.defence = defence;
    }

    private GameCharacter (GameCharacter original) {
        this.type = original.type;
        this.attackPower = original.attackPower;
        this.health = original.health;
        this.speed = original.speed;
        this.defence = original.defence;
    }

    @Override
    public GameCharacter copy() {
        return new GameCharacter(this);
    }

    public void setHealth(int health) {
        this.health = health;
    }

    @Override
    public String toString() {
        return "GameCharacterType : " + type + "\n"
                + " Health : " + health + "\n"
                + " AttackPower : " + attackPower + "\n"
                + " Speed : " + speed + "\n"
                + " Defence : " + defence + "\n";
    }

}
