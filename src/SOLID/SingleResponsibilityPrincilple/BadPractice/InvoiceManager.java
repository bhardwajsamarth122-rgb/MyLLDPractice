package SOLID.SingleResponsibilityPrincilple.BadPractice;

import java.math.BigDecimal;

public class InvoiceManager {

    public void manage(BigDecimal bill) {
        calcBill(bill);
        saveInvoice();
        sendEmail();
    }

    private void calcBill(BigDecimal bill) {
        bill = bill.add(bill.multiply(new BigDecimal("0.18")));
        System.out.println("Final Bill : " + bill);
    }

    private void saveInvoice() {
        System.out.println("Invoice is been created !");
    }

    private void sendEmail() {
        System.out.println("Mail sent !");
    }
}
