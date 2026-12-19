package DesignPattern.adapterDesignPattern.adapter;

import DesignPattern.adapterDesignPattern.Gateway.PaymentGateway;
import DesignPattern.adapterDesignPattern.forignPayment.StripePaymentAPI;

public class StripeAdapter implements PaymentGateway {
    private final StripePaymentAPI spi = new StripePaymentAPI();

    @Override
    public void pay(double amount) {
        spi.makePayment(amount);
    }
}
