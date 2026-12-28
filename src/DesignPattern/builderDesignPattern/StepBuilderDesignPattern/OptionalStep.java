package DesignPattern.builderDesignPattern.StepBuilderDesignPattern;



public interface OptionalStep {

    public OptionalStep graphicCard(String graphicCard);

    public Computer build();

}
