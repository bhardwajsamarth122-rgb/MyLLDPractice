package DesignPattern.factoryDesignPattern.SimpleFactoryDesign;

import DesignPattern.factoryDesignPattern.SimpleFactoryDesign.button.Button;
import DesignPattern.factoryDesignPattern.SimpleFactoryDesign.factory.ButtonFactory;

public class LoginScreen {
    private final ButtonFactory bf = new ButtonFactory();

    public void render(String os) {
        Button button = bf.createButton(os);
        button.render();
    }
}
