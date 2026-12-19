package DesignPattern.adapterDesignPattern.localPayment;

import DesignPattern.adapterDesignPattern.Gateway.PaymentGateway;

public class InHouseGateway implements PaymentGateway {
    @Override
    public void pay(double amount) {
        System.out.println("Payment Using InHouseGateway of " + amount + "  amount Successfully Completed !");
    }
}
