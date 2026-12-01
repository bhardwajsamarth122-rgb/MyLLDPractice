package SOLID.DependencyInversionPrinciple.GoodPractice;

public class SMSNotificationService implements SendNotification {
    @Override
    public void send(Order order) {
        System.out.println("Notification is Send to root Number : " + order.getPhoneNumber());
    }
}
