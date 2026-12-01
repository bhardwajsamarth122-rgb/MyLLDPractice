package SOLID.DependencyInversionPrinciple.GoodPractice;

public class Main {
    static PlaceOrder placeOrder = new PlaceOrder(new EmailNotificationService());
    public static void main(String[] args) {
        Order order = new Order(14532L, "samarthbhardwaj@gmail.com", 9068733460L);
        placeOrder.placeOrder(order);
    }
}
