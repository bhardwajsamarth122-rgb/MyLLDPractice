package DesignPattern.factoryDesignPattern.FactoryMethod.dialog;

import DesignPattern.factoryDesignPattern.FactoryMethod.button.Button;
import DesignPattern.factoryDesignPattern.FactoryMethod.button.WindowButton;

public class WindowsDialogButton extends Dialog{
    @Override
    protected Button createButton() {
        return new WindowButton();
    }
}
