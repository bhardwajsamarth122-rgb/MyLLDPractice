package SOLID.LiskovSubstitutionPrinciple.GoodPractice;

public class SavingAccount implements WithdrawableBankAccount{
    double balance = 0;

    @Override
    public void withdraw(double amount) {
        if(amount < balance) {
            throw new RuntimeException();
        }
        balance -= amount;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
    }
}
