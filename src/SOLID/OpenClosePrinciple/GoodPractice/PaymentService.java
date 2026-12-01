package SOLID.OpenClosePrinciple.GoodPractice;

public class PaymentService {
    private final PaymentMakingServices paymentMaker;

    public PaymentService(PaymentMakingServices paymentMaker) {
        this.paymentMaker = paymentMaker;

    }

    public void pay(String type) {
        paymentMaker.pay(type);
    }
}
