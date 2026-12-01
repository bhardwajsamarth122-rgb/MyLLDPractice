package SOLID.DependencyInversionPrinciple.GoodPractice;

public class EmailNotificationService implements SendNotification {

    @Override
    public void send(Order order) {
        System.out.println("Notification Sent to : " + order.getEmail());
    }
}
