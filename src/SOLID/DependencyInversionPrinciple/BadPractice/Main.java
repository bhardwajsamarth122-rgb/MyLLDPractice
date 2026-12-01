package SOLID.DependencyInversionPrinciple.BadPractice;

public class Main {
    static PlaceOrder placeOrder = new PlaceOrder();
    public static void main(String[] args) {
        placeOrder.placeOrder();
    }
}
