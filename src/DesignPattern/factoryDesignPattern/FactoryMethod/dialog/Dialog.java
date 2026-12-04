package DesignPattern.factoryDesignPattern.FactoryMethod.dialog;

import DesignPattern.factoryDesignPattern.FactoryMethod.button.Button;

public abstract class Dialog {
    public Button render() {
        return createButton();
    }

    abstract Button createButton();
}
