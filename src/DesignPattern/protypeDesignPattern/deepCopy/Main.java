package DesignPattern.protypeDesignPattern.deepCopy;

public class Main {
    public static void main(String[] args) {
        GameCharacter warrior1 = new GameCharacter(
                "Assasin",
                100,
                98,
                93,
                89,
                new Weapon("Sword", 92)
        );

//        GameCharacter warrior2 = warrior1.shallowCopy();
        GameCharacter warrior2 = warrior1.copy();

        System.out.println(warrior1.getWeapon() == warrior2.getWeapon());
    }
}
