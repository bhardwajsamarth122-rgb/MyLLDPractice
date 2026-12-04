package DesignPattern.factoryDesignPattern.SimpleFactoryDesign.button;

public class WindowButton implements Button{

    @Override
    public void render() {
        System.out.println("Rendering Windows Button");
    }
}
