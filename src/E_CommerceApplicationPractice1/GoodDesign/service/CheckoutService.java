package E_CommerceApplicationPractice1.GoodDesign.service;

import E_CommerceApplicationPractice1.GoodDesign.dto.CheckoutRequest;
import E_CommerceApplicationPractice1.GoodDesign.entity.CartItem;
import E_CommerceApplicationPractice1.GoodDesign.entity.Order;
import E_CommerceApplicationPractice1.GoodDesign.helper.discountCalculator.DiscountCalculator;
import E_CommerceApplicationPractice1.GoodDesign.interfaces.IPriceCalculator;
import E_CommerceApplicationPractice1.GoodDesign.interfaces.OrderNotifier;
import E_CommerceApplicationPractice1.GoodDesign.interfaces.OrderRepository;

import java.util.List;

public class CheckoutService {

    private final IPriceCalculator priceCalculator;
    private final DiscountCalculator discountCalculator;
    private final OrderNotifier notificationService;
    private final OrderRepository orderRepository;
    private final PaymentService paymentService;

    public CheckoutService(IPriceCalculator priceCalculator,
                           DiscountCalculator discountCalculator,
                           OrderNotifier notificationService,
                           OrderRepository orderRepository,
                           PaymentService paymentService) {
        this.priceCalculator = priceCalculator;
        this.discountCalculator = discountCalculator;
        this.notificationService = notificationService;
        this.orderRepository = orderRepository;
        this.paymentService = paymentService;
    }

    public Order placeOrder(CheckoutRequest request) {
      if(request.getItems() == null || request.getItems().isEmpty()) {
          throw new IllegalArgumentException(("Cart is empty"));
      }

      List<CartItem> list = request.getItems();

      double subtotal = priceCalculator.calculateSubtotal(list);

      double discount = discountCalculator.calculateDiscount(request.getCouponCode(),
              subtotal);


      double total = Math.max(0, subtotal - discount);

      paymentService.ProcessPayment(request.getPaymentMethod(), request.getPaymentDetails(), total);

     Order order = orderRepository.save(total, request.getEmail());

     notificationService.sendNotification(order);

      return order;
    }


    public Order find(Long id) {
        return orderRepository.find(id);
    }


}
