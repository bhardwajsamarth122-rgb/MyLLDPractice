package SOLID.DependencyInversionPrinciple.BadPractice;

public class EmailService {
    public void sendEmail(String email) {
        System.out.println("Email Sent to (" + email + ") email Id");
    }
}
