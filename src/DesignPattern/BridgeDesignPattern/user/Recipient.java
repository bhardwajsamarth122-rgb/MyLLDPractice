package DesignPattern.BridgeDesignPattern.user;

public class Recipient {
    private final String phone;
    private final String email;

    public Recipient (String phone, String email) {
        this.phone = phone;
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }
}
