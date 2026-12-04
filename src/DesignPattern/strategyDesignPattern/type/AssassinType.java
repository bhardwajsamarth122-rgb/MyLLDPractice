package DesignPattern.strategyDesignPattern.type;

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
