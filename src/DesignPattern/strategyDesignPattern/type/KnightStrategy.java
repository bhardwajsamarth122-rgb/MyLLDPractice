package DesignPattern.strategyDesignPattern.type;
// Strategy Design Pattern

public class KnightStrategy implements CharacterTypeStrategy{
    @Override
    public String getTypeName() {
        return "KNIGHT";
    }

    @Override
    public void specialMove() {
        System.out.println("Performs a shield bash!");
    }
}
