package SOLID.LiskovSubstitutionPrinciple.GoodPractice;

public class Main {
    static WithdrawableBankAccount account1 = new SavingAccount();
    static BankAccount account2 = new FixedDepositAccount();
    public static void main(String[] samarthInputs) {
        account1.deposit(234.3);
        System.out.println(account1.getBalance());

        account2.deposit(5568);
        System.out.println(account2.getBalance());

        // withdraw method is not given in NonWithdrawableBankAccount
    }
}