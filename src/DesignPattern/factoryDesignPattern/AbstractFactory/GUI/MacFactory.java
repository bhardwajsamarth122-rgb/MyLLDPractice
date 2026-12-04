package DesignPattern.factoryDesignPattern.AbstractFactory.GUI;

import DesignPattern.factoryDesignPattern.AbstractFactory.product.button.Button;
import DesignPattern.factoryDesignPattern.AbstractFactory.product.button.MacButton;
import DesignPattern.factoryDesignPattern.AbstractFactory.product.checkBox.CheckBox;
import DesignPattern.factoryDesignPattern.AbstractFactory.product.checkBox.MacCheckBox;

public class MacFactory  extends GuiFactory{
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new MacCheckBox();
    }
}
