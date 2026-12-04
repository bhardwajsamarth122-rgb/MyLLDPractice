package DesignPattern.factoryDesignPattern.FactoryMethod;

import DesignPattern.factoryDesignPattern.FactoryMethod.button.Button;
import DesignPattern.factoryDesignPattern.FactoryMethod.dialog.Dialog;
import DesignPattern.factoryDesignPattern.FactoryMethod.dialog.MacDialogButton;

import java.awt.*;

public class Main {
    public static void main(String[] args) {
        Dialog dialog = new MacDialogButton();
        Button button = dialog.render();
        button.render();
    }
}
