package SOLID.OpenClosePrinciple.GoodPractice;

import java.util.Locale;

public class UpiPayment implements PaymentMakingServices {

    @Override
    public void pay(String type) {
        type = type.toUpperCase(Locale.ENGLISH);
        if(!Type.UPI.name().equals(type)) {
            throw new UnsupportedOperationException();
        } else {
            System.out.println("Payment is completed by : " + Type.UPI);
        }
    }
}
