package DesignPattern.strategyDesignPattern.type;
// Strategy Design Pattern

public class AssassinType implements CharacterTypeStrategy{
    @Override
    public String getTypeName() {
        return "";
    }

    @Override
    public void specialMove() {
        System.out.println("Perform a stealth strike!");
    }
}
