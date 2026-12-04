package DesignPattern.factoryDesignPattern.AbstractFactory.GUI;

import DesignPattern.factoryDesignPattern.AbstractFactory.product.button.Button;
import DesignPattern.factoryDesignPattern.AbstractFactory.product.checkBox.CheckBox;

public abstract class GuiFactory {
    public abstract Button createButton();
    public abstract CheckBox createCheckBox();
}
