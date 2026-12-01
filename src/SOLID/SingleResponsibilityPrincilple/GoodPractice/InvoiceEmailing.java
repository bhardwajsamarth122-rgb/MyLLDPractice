package SOLID.SingleResponsibilityPrincilple.GoodPractice;

public class InvoiceEmailing {
    public void send(Invoice invoice) {
        System.out.println(
                "Invoice Sent with Total of : " + invoice.getSumtotal() +
                        " to Email : " + invoice.getEmail()
        );
    }
}
