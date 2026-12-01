package SOLID.OpenClosePrinciple.BadPractice;

public class PaymentService {
    public void pay(String type) {
        if(type.equals("UPI")) {
            System.out.println("Payment has been completed with UPI !");
        } else if(type.equals("CREDIT_CARD")){
            System.out.println("Payment has been made by Credit Card");
        } else {
            throw new UnsupportedOperationException("Payment Type Might not be supported");
        }
    }
}
