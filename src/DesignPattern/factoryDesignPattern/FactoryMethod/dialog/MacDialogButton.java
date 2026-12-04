package DesignPattern.factoryDesignPattern.FactoryMethod.dialog;

import DesignPattern.factoryDesignPattern.FactoryMethod.button.Button;
import DesignPattern.factoryDesignPattern.FactoryMethod.button.MacButton;

public class MacDialogButton extends Dialog{
    @Override
    protected Button createButton() {
        return new MacButton();
    }
}
