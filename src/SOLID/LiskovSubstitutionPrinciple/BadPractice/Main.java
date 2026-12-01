package SOLID.LiskovSubstitutionPrinciple.BadPractice;

public class Main {
    private final static BankAccount account1 = new SavingAccount(0.0);
    private final static BankAccount account2 = new FixedDepositAccount(1353);
    public static void main(String[] args) {

        account1.deposit(1034.233);
        System.out.println(account1.getBalance());

        System.out.println("Account 2 balance : " + account2.getBalance());
        // withdraw method is not available in this account type
        // this is breaking a promis to client that is made to the client to make bank account having withdraw functionality !
        account2.withdraw(233);

    }
}
