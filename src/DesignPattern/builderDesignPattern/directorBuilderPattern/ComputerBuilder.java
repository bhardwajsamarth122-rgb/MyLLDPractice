package DesignPattern.builderDesignPattern.directorBuilderPattern;

public interface ComputerBuilder {
    public ComputerBuilder processor(String processor);
    public ComputerBuilder ram(Long ram);
    public ComputerBuilder storage(Long storage);
    public ComputerBuilder graphicCard(String graphicCard);
    public Computer build();
}
