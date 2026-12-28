package DesignPattern.builderDesignPattern.StepBuilderDesignPattern;

public class Main {
    public static void main(String[] args) {
        Computer gamingPc = Computer.getBuilder().type(Type.GAMING)
                .processor("Ryzen 7").ram(24).storage(1024).graphicCard("RTX 5050").build();

        Computer basicPc = Computer.getBuilder().type(Type.GENERAL)
                .processor("Ryzen 3").ram(6).storage(526).build();


        System.out.println(gamingPc.toString());
        System.out.println("<---------------- Next PC ---------------->");
        System.out.println(basicPc.toString());
    }
}
