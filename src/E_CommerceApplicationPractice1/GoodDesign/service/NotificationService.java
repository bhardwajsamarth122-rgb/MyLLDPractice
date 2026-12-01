package E_CommerceApplicationPractice1.GoodDesign.service;

import E_CommerceApplicationPractice1.GoodDesign.entity.Order;
import E_CommerceApplicationPractice1.GoodDesign.interfaces.OrderNotifier;

public class NotificationService implements OrderNotifier {

    @Override
    public void sendNotification(Order order) {
        System.out.println("Sending confirmation email to : " + order.getEmail());
    }
}
