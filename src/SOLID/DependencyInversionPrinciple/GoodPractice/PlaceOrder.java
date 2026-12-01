package SOLID.DependencyInversionPrinciple.GoodPractice;

public class PlaceOrder {
    private final SendNotification sendNotification;

    public PlaceOrder (SendNotification sendNotification) {
        this.sendNotification = sendNotification;
    }

    public void placeOrder(Order order) {
        System.out.println("Order Placed");

        try{
            Thread.sleep(1000);
            sendNotification.send(order);
        } catch (Exception e) {

        }
    }
}
