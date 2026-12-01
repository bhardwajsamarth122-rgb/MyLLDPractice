package SOLID.SingleResponsibilityPrincilple.GoodPractice;

public class Main {
    public static void main(String[] args) {
        Invoice invoice = new Invoice("bhardwajsamarth122@gmail.com", 194.345);
        BillingService billingService = new BillingService();
        billingService.billing(invoice);
    }
}
