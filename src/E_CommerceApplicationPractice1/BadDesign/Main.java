package E_CommerceApplicationPractice1.BadDesign;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<CartItem> items = List.of(
                new CartItem("Keyboard", 1400, 1),
                new CartItem("Mouse", 700, 2)
        );

        CheckoutRequest request = new CheckoutRequest(
                items,
                "SAVE10",
                "UPI",
                "samarth@upi",
                "samarth122@gmail.com"
        );

        CheckoutService checkoutService = new CheckoutService();

        Order order = checkoutService.placeOrder(request);

        System.out.println("Order placed: " + order.getOrderId());
        System.out.println("Order amount: " + order.getTotal());

    }
}
