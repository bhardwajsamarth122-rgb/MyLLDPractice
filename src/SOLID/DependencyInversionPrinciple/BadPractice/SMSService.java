package SOLID.DependencyInversionPrinciple.BadPractice;

public class SMSService {
    public void sendSMS(String phoneNumber) {
        System.out.println("Email Sent to (" + phoneNumber + ") email Id");
    }
}
