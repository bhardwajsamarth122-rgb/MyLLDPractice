package DesignPattern.factoryDesignPattern.SimpleFactoryDesign.factory;

import DesignPattern.factoryDesignPattern.SimpleFactoryDesign.button.Button;
import DesignPattern.factoryDesignPattern.SimpleFactoryDesign.button.MacButton;
import DesignPattern.factoryDesignPattern.SimpleFactoryDesign.button.WindowButton;

public class ButtonFactory {


    public Button createButton(String os) {
        if(os.equals("MAC_OS")) {
            return new MacButton();
        } else if(os.equals("WINDOWS_OS")) {
            return new WindowButton();
        }

        throw new IllegalArgumentException("Button support only MAC_OS and WINDOWS_OS");
    }
}
