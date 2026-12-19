package DesignPattern.adapterDesignPattern.adapter;

import DesignPattern.adapterDesignPattern.Gateway.PaymentGateway;
import DesignPattern.adapterDesignPattern.forignPayment.RazorPaymentAPI;

public class RazorAdapter implements PaymentGateway {
    private final RazorPaymentAPI rpi = new RazorPaymentAPI();

    @Override
    public void pay(double amount) {
        rpi.paymentProcessing(amount);
    }
}
