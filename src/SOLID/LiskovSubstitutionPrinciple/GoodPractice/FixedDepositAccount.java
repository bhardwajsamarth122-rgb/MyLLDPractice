package SOLID.LiskovSubstitutionPrinciple.GoodPractice;

public class FixedDepositAccount implements BankAccount{
    double balance = 0;
    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
    }
}
