package E_CommerceApplicationPractice1.GoodDesign.helper.payments;

import E_CommerceApplicationPractice1.GoodDesign.interfaces.PaymentProcessor;

public class CardPaymentProcessor implements PaymentProcessor {
    @Override
    public String supports() {
        return "CARD";
    }

    @Override
    public void processPayment( String paymentDetails, double amount) {
        System.out.println("Payment successful using Card : " + paymentDetails +
                "\n" + "Payment amount : " + amount);
    }
}
