package DesignPattern.facadeDesignPattern.facade;

import DesignPattern.facadeDesignPattern.subSystem.InventoryService;
import DesignPattern.facadeDesignPattern.subSystem.NotificationService;
import DesignPattern.facadeDesignPattern.subSystem.OrderService;
import DesignPattern.facadeDesignPattern.subSystem.PaymentService;

public class CheckoutFacade {

    private final InventoryService inventoryService;
    private final PaymentService paymentService;
    private final OrderService orderService;
    private final NotificationService notificationService;


    public CheckoutFacade(InventoryService inventoryService,
                          PaymentService paymentService,
                          OrderService orderService,
                          NotificationService notificationService) {
        this.inventoryService = inventoryService;
        this.paymentService = paymentService;
        this.orderService = orderService;
        this.notificationService = notificationService;
    }

    public void placeOrder(String userId, String productId, double amount) {
        if(!inventoryService.isAvailable(productId)) {
            System.out.println("Product out of stock");
            return;
        }
        if(!paymentService.processPayment(userId, amount)) {
            System.out.println("Payment failed");
            return;
        }
        inventoryService.reduceStock(productId);
        String orderId = orderService.createOrder(userId, productId);
        notificationService.sendConfirmation(userId, orderId);
    }
}
