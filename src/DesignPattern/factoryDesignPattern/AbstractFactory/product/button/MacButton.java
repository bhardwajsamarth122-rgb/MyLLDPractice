package DesignPattern.factoryDesignPattern.AbstractFactory.product.button;

public class MacButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering Mac Button");
    }
}
