package SOLID.LiskovSubstitutionPrinciple.GoodPractice;

public interface WithdrawableBankAccount extends BankAccount{
    public void withdraw(double amount);
}
