package E_CommerceApplicationPractice1.GoodDesign.interfaces;

import E_CommerceApplicationPractice1.GoodDesign.entity.Order;

public interface OrderNotifier {
    void sendNotification(Order order);
}
