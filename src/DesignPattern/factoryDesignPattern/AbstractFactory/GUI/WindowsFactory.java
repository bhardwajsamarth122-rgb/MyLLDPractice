package DesignPattern.factoryDesignPattern.AbstractFactory.GUI;

import DesignPattern.factoryDesignPattern.AbstractFactory.product.button.Button;
import DesignPattern.factoryDesignPattern.AbstractFactory.product.button.WindowButton;
import DesignPattern.factoryDesignPattern.AbstractFactory.product.checkBox.CheckBox;
import DesignPattern.factoryDesignPattern.AbstractFactory.product.checkBox.WindowsCheckBox;

public class WindowsFactory extends GuiFactory{
    @Override
    public Button createButton() {
        return new WindowButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new WindowsCheckBox();
    }
}
