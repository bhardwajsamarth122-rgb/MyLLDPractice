package SOLID.OpenClosePrinciple.GoodPractice;

public class Main {

    static PaymentService payment = new PaymentService(new UpiPayment());

    public static void main(String[] args) {
        payment.pay("UPI");
        payment.pay("upi");
        payment.pay("uip"); // Throw an Exception
    }
}
