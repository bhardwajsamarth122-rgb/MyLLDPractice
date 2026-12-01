package SOLID.LiskovSubstitutionPrinciple.BadPractice;

public class SavingAccount extends BankAccount{

    public SavingAccount(double balance) {
        super(balance);
    }

    @Override
    public void deposit(double amount) {
        super.setBalance(super.getBalance() + amount);
    }

    @Override
    public void withdraw(double amount) {
        if(amount > super.getBalance()) {
            throw new RuntimeException("Insufficient Balance");
        }
        super.setBalance(super.getBalance() - amount);
    }

    public double getBalance() {
        return super.getBalance();
    }

}
