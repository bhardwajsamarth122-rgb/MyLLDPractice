package DesignPattern.factoryDesignPattern.SimpleFactoryDesign;

public class Main {
    public static void main(String[] args) {
        LoginScreen login = new LoginScreen();
        login.render("WINDOWS_OS");
    }
}
