package SOLID.DependencyInversionPrinciple.GoodPractice;

public class Order {
    private Long OrderId;
    private String email;
    private Long phoneNumber;

    public Order(Long orderId, String email, Long phoneNumber) {
        OrderId = orderId;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public Long getOrderId() {
        return OrderId;
    }

    public void setOrderId(Long orderId) {
        OrderId = orderId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(Long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
