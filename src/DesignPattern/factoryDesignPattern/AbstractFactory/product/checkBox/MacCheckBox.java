package DesignPattern.factoryDesignPattern.AbstractFactory.product.checkBox;

public class MacCheckBox implements CheckBox{
    @Override
    public void render() {
        System.out.println("Rendering Mac CheckBox");
    }
}
