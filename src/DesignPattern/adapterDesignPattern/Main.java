package DesignPattern.adapterDesignPattern;

import DesignPattern.adapterDesignPattern.adapter.StripeAdapter;

public class Main {
    public static void main(String[] args) {
        double amount = 234.45;
        CheckOutService cos = new CheckOutService(new StripeAdapter());
        cos.checkOut(amount);
    }
}
