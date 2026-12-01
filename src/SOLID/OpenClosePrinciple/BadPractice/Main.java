package SOLID.OpenClosePrinciple.BadPractice;

public class Main {
    private final static PaymentService paymentService
            = new PaymentService();
    public static void main(String[] args) {
        paymentService.pay("UPI");
        paymentService.pay("NET-BANKING");
    }
}
