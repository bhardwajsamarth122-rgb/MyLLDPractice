package SOLID.SingleResponsibilityPrincilple.GoodPractice;

import java.math.BigDecimal;

public class InvoiceCalculator {
    public double calcBill(double bill) {
        BigDecimal total = new BigDecimal(bill);
        total = total.add(total.multiply(new BigDecimal("0.18")));
        System.out.println("Total : " + total);
        return total.doubleValue();
    }
}
