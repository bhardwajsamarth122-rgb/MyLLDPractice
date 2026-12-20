package DesignPattern.facadeDesignPattern;


import DesignPattern.facadeDesignPattern.facade.CheckoutFacade;
import DesignPattern.facadeDesignPattern.subSystem.InventoryService;
import DesignPattern.facadeDesignPattern.subSystem.NotificationService;
import DesignPattern.facadeDesignPattern.subSystem.OrderService;
import DesignPattern.facadeDesignPattern.subSystem.PaymentService;


public class Main {

    public static void main(String[] args) {
        CheckoutFacade checkout = new CheckoutFacade(
                new InventoryService(),
                new PaymentService(),
                new OrderService(),
                new NotificationService()
        );
        checkout.placeOrder("U101", "P101", 1500);
    }

}
