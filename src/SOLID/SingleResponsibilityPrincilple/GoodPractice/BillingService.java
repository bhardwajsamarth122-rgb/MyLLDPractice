package SOLID.SingleResponsibilityPrincilple.GoodPractice;

public class BillingService {
    private final InvoiceCalculator invoiceCalculator = new InvoiceCalculator();
    private final InvoiceEmailing invoiceEmailing = new InvoiceEmailing();
    private final InvoiceRepository invoiceRepository = new InvoiceRepository();
    public  void billing(Invoice invoice) {
        double total = invoiceCalculator.calcBill(invoice.getSumtotal());
        invoice.setSumtotal(total);
        invoiceEmailing.send(invoice);
        invoiceRepository.save();
    }
}
