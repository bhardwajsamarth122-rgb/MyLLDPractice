package DesignPattern.adapterDesignPattern.forignPayment;

public class StripePaymentAPI {
    public void makePayment(double amount) {
        System.out.println("Payment Using StripePaymentGateway of " + amount + "  amount Successfully Completed !");

    }
}
