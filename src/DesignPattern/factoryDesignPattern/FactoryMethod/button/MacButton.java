package DesignPattern.factoryDesignPattern.FactoryMethod.button;

public class MacButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering Mac Button");
    }
}
