package SOLID.LiskovSubstitutionPrinciple.BadPractice;

abstract class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public abstract void deposit(double amount);

    public abstract void withdraw(double amount);

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double amount) {
        balance = amount;
    }
}
