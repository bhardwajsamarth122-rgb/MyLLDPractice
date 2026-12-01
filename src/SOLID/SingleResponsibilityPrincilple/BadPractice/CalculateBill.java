package SOLID.SingleResponsibilityPrincilple.BadPractice;

import java.math.BigDecimal;

public class CalculateBill {
    private final BigDecimal bill;
    private final InvoiceManager manager = new InvoiceManager();

    public CalculateBill (double bill) {
        this.bill = new BigDecimal(bill);
    }

    public void makeBill() {
        manager.manage(bill);
    }

}
