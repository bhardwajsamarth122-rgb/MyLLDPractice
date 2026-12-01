package SOLID.DependencyInversionPrinciple.BadPractice;

public class PlaceOrder {
    private final EmailService es = new EmailService();
    public void placeOrder() {
        System.out.println("Order Placed");
        es.sendEmail("samarthbhardwaj122@gmail.com");
    }
}
