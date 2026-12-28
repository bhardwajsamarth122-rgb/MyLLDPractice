package DesignPattern.builderDesignPattern.directorBuilderPattern;

public class Main {
    public static void main(String[] args) {
        DirectorComputer computerBuilder = new DirectorComputer(new StandardComputerBuilder());
        Computer gamingPc = computerBuilder.gamingPc();
        System.out.println("Type : " +  "Gaming PC" + "\n" + gamingPc.toString());
    }
}
