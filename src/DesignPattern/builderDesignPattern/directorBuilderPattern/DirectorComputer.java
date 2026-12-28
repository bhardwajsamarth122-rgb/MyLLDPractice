package DesignPattern.builderDesignPattern.directorBuilderPattern;

public class DirectorComputer {
    private final StandardComputerBuilder computerBuilder;

    public DirectorComputer(StandardComputerBuilder standardComputerBuilder) {
        this.computerBuilder = standardComputerBuilder;
    }

    public Computer gamingPc() {
        return computerBuilder.processor("Ryzen 7")
                .ram(32L)
                .storage(1024L)
                .graphicCard("RTX5060")
                .build();
    }

    public Computer devPc() {
        return computerBuilder.processor("integrated")
                .ram(32L)
                .storage(1024L)
                .graphicCard("intel 7")
                .build();
    }

    public Computer officePc() {
        return computerBuilder.processor("Ryzen 5")
                .ram(8L)
                .storage(256L)
                .graphicCard("integrated")
                .build();
    }
}
