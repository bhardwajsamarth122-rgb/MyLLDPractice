package SOLID.SingleResponsibilityPrincilple.BadPractice;

public class Main {
    public static void main(String[] args) {
        double totalSum = 100;
        CalculateBill calculateBill = new CalculateBill(totalSum);
        calculateBill.makeBill();
    }
}
