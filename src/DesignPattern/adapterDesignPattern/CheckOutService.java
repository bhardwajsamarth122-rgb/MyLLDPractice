package DesignPattern.adapterDesignPattern;

import DesignPattern.adapterDesignPattern.Gateway.PaymentGateway;

public class CheckOutService {
    private final PaymentGateway pg;
    public CheckOutService(PaymentGateway pg) {
        this.pg = pg;
    }
    public void checkOut(double amount) {
        pg.pay(amount);
    }
}
