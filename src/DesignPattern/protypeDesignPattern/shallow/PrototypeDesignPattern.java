package DesignPattern.protypeDesignPattern.shallow;

public class PrototypeDesignPattern {
    public static void main(String[] args) {
        GameCharacter gameCharacter = new GameCharacter("Assassin", 100, 98, 93, 89);
        System.out.println(gameCharacter.toString());
        GameCharacter gameCharacter1 = gameCharacter.copy();
        System.out.println(gameCharacter1.toString());
        System.out.println(
                 gameCharacter == gameCharacter1
        );
    }
}
