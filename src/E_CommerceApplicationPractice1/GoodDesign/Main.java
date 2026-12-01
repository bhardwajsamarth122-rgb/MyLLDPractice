package E_CommerceApplicationPractice1.GoodDesign;

import E_CommerceApplicationPractice1.GoodDesign.service.CheckoutService;
import E_CommerceApplicationPractice1.GoodDesign.helper.coupon.Flat100Discount;
import E_CommerceApplicationPractice1.GoodDesign.helper.coupon.Save10Discount;
import E_CommerceApplicationPractice1.GoodDesign.helper.discountCalculator.DiscountCalculator;
import E_CommerceApplicationPractice1.GoodDesign.helper.payments.CardPaymentProcessor;
import E_CommerceApplicationPractice1.GoodDesign.helper.payments.UPIPaymentProcessor;
import E_CommerceApplicationPractice1.GoodDesign.helper.priceCalculator.SimplePriceCalculator;
import E_CommerceApplicationPractice1.GoodDesign.interfaces.DiscountPolicy;
import E_CommerceApplicationPractice1.GoodDesign.interfaces.OrderRepository;
import E_CommerceApplicationPractice1.GoodDesign.interfaces.PaymentProcessor;
import E_CommerceApplicationPractice1.GoodDesign.repository.InMemoryOrderRepository;
import E_CommerceApplicationPractice1.GoodDesign.service.NotificationService;
import E_CommerceApplicationPractice1.GoodDesign.service.PaymentService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<DiscountPolicy> discounts = List.of(
                new Save10Discount(),
                new Flat100Discount()
        );

        List<PaymentProcessor> payments = List.of(
                new CardPaymentProcessor(),
                new UPIPaymentProcessor()
        );

        OrderRepository orderRepository = new InMemoryOrderRepository();

        CheckoutService checkoutService = new CheckoutService(
                new SimplePriceCalculator(),
                new DiscountCalculator(discounts),
                new NotificationService(),
                orderRepository,
                new PaymentService(payments)
        );


    }
}
