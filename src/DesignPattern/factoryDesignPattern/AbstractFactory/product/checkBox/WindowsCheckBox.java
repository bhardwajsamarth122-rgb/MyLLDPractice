package DesignPattern.factoryDesignPattern.AbstractFactory.product.checkBox;

public class WindowsCheckBox implements CheckBox{
    @Override
    public void render() {
        System.out.println("Rendering CheckBox of Windows");
    }
}
