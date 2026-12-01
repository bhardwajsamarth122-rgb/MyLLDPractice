package E_CommerceApplicationPractice1.GoodDesign.helper.payments;

import E_CommerceApplicationPractice1.GoodDesign.interfaces.PaymentProcessor;

public class UPIPaymentProcessor implements PaymentProcessor {
    @Override
    public String supports() {
        return "UPI";
    }


    @Override
    public void processPayment( String paymentDetails, double amount) {
        System.out.println("Payment successful using UPI : " + paymentDetails +
                "\n" + "Payment amount : " + amount);
    }
}
