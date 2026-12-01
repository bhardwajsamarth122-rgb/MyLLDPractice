package SOLID.LiskovSubstitutionPrinciple.BadPractice;

public class FixedDepositAccount extends BankAccount{

    public FixedDepositAccount(double balance) {
        super(balance);
    }

    @Override
    public void deposit(double amount) {
        super.setBalance(super.getBalance() + amount + (amount * 0.12));
    }

    @Override
    public void withdraw(double amount) {
      throw new UnsupportedOperationException("This Operation is not been available in this Account Type !");
    }

    public double getBalance() {
        return super.getBalance();
    }
}
