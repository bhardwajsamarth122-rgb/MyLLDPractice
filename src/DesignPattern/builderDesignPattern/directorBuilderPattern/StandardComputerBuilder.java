package DesignPattern.builderDesignPattern.directorBuilderPattern;

public class StandardComputerBuilder implements ComputerBuilder{

    private  String processor;
    private  Long ram;
    private  Long storage;
    private  String graphicCard = "Integrated";


    @Override
    public ComputerBuilder processor(String processor) {
        this.processor = processor;
        return this;
    }

    @Override
    public ComputerBuilder ram(Long ram) {
        this.ram = ram;
        return this;
    }

    @Override
    public ComputerBuilder storage(Long storage) {
        this.storage = storage;
         return this;
    }

    @Override
    public ComputerBuilder graphicCard(String graphicCard) {
        if(graphicCard != null && !graphicCard.isBlank()){
            this.graphicCard = graphicCard;
        }
        return this;
    }

    @Override
    public Computer build() {
        return new Computer(processor, ram, storage, graphicCard);
    }
}
