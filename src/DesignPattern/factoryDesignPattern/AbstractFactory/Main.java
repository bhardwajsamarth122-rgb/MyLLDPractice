package DesignPattern.factoryDesignPattern.AbstractFactory;

import DesignPattern.factoryDesignPattern.AbstractFactory.GUI.GuiFactory;
import DesignPattern.factoryDesignPattern.AbstractFactory.GUI.WindowsFactory;
import DesignPattern.factoryDesignPattern.AbstractFactory.product.button.Button;
import DesignPattern.factoryDesignPattern.AbstractFactory.product.checkBox.CheckBox;

public class Main {
    public static void main(String[] args) {
        GuiFactory windowFactory = new WindowsFactory();
        Button button = windowFactory.createButton();
        CheckBox checkBox = windowFactory.createCheckBox();
        button.render();
        checkBox.render();
    }
}
