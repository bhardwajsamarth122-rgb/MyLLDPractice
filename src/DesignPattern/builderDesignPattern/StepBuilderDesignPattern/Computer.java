package DesignPattern.builderDesignPattern.StepBuilderDesignPattern;


public class Computer {
    private final String processor;
    private final int ram;
    private final int storage;
    private final String graphicCard;
    private final Type type;

    public Computer(Builder builder) {
        this.type = builder.type;
        this.processor = builder.processor;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.graphicCard = builder.graphicCard;
    }

    public static TypeStep getBuilder() {
        return new Builder();
    }

    public static class Builder implements ProcessorStep, RamStep,
            StorageStep, OptionalStep, TypeStep {
        private  String processor;
        private  int ram;
        private  int storage;
        private  String graphicCard = "No-GraphicCard";
        private Type type;

        @Override
        public OptionalStep graphicCard(String graphicCard) {
            this.graphicCard = graphicCard;
            return this;
        }

        @Override
        public Computer build() {
            return new Computer(this);
        }

        @Override
        public RamStep processor(String processor) {
            this.processor = processor;
            return this;
        }

        @Override
        public StorageStep ram(int ram) {
            this.ram = ram;
            return this;
        }

        @Override
        public OptionalStep storage(int storage) {
            this.storage = storage;
            return this;
        }

        @Override
        public ProcessorStep type(Type type) {
            this.type = type;
            return this;
        }
    }

    public String getProcessor() {
        return processor;
    }

    public int getRam() {
        return ram;
    }

    public int getStorage() {
        return storage;
    }

    public String getGraphicCard() {
        return graphicCard;
    }

    @Override
    public String toString() {

             return   "Type : " + type +  "\n" +
                "Processor : " + processor + "\n" +
                "Ram : " + ram+ " Gb"  + "\n" +
                "Storage : " + storage + " Gb" + "\n" +
                "Graphic Card : " + graphicCard ;

    }
}
