package E_CommerceApplicationPractice1.BadDesign;

import jdk.swing.interop.SwingInterOpUtils;

import java.util.HashMap;
import java.util.Map;

public class CheckoutService {

    private final Map<Long, Order> orders = new HashMap<>();
    private Long nextId = 1L;

    public Order placeOrder(CheckoutRequest request) {
      if(request.getItems() == null || request.getItems().isEmpty()) {
          throw new IllegalArgumentException(("Cart is empty"));
      }

      double subtotal = 0;

      for(CartItem item : request.getItems()) {
            subtotal += (item.getPrice() * item.getQuantity());
      }

      double discount = 0;

      if("SAVE10".equals(request.getCouponCode())) {
          discount = subtotal * 0.10;
      } else if(subtotal > 150 && "FLAT100".equals(request.getCouponCode())) {
          discount = 100;
      }

      double total = Math.max(0, subtotal - discount);

      if("CARD".equals(request.getPaymentMethod())) {
          if(request.getPaymentDetails() == null ||
                  request.getPaymentDetails().startsWith("card_")) {
              throw new IllegalArgumentException("Invalid card token");
          }
          System.out.println("Charging card : " + total);
      } else if("UPI".equals(request.getPaymentMethod())) {
          if(request.getPaymentDetails() == null ||
                  request.getPaymentDetails().startsWith("@")) {
              throw new IllegalArgumentException("Invalid UPI ID");
          }
          System.out.println("Collecting UPI payment : " + total);
      } else {
          throw new IllegalArgumentException(
                  "Unsupported Payment Method"
          );
      }

      Order order = new Order(nextId++, total, request.getEmail());
      orders.put(order.getOrderId(), order);

      System.out.println("Order saved : " + order.getOrderId());

      System.out.println("Sending email to : " + order.getEmail());

      return order;
    }



}
