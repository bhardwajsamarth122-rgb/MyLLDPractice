package E_CommerceApplicationPractice1.GoodDesign.interfaces;

public interface PaymentProcessor {
    public String supports();
    public void processPayment(String paymentDetails, double amount);
}
