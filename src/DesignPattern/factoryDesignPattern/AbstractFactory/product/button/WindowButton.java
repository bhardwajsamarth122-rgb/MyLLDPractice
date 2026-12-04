package DesignPattern.factoryDesignPattern.AbstractFactory.product.button;

public class WindowButton implements Button {

    @Override
    public void render() {
        System.out.println("Rendering Windows Button");
    }
}
