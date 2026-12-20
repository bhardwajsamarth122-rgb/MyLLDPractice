package DesignPattern.strategyDesignPattern.type;
// Strategy Design Pattern

public class WarriorType implements  CharacterTypeStrategy{
    @Override
    public String getTypeName() {
        return "WARRIOR";
    }

    @Override
    public void specialMove() {
        System.out.println("Performs a powerful battle roar!");
    }
}
