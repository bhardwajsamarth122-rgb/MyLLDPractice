package DesignPattern.builderDesignPattern.directorBuilderPattern;

public class Computer {
    private final String processor;
    private final Long ram;
    private final Long storage;
    private final String graphicCard;

    public Computer(String processor, Long ram,
                       Long storage, String graphicCard) {
        this.processor = processor;
        this.ram = ram;
        this.storage = storage;
        this.graphicCard = graphicCard;
    }

    public String getProcessor() {
        return processor;
    }

    public Long getRam() {
        return ram;
    }

    public Long getStorage() {
        return storage;
    }

    public String getGraphicCard() {
        return graphicCard;
    }

    @Override
    public String toString() {

             return   "Configuration : " + "\n" +
                        "Processor : " + processor + "\n" +
                        "Ram : " + ram+ " Gb"  + "\n" +
                        "Storage : " + storage + " Gb" + "\n" +
                        "Graphic Card : " + graphicCard ;

    }
}
