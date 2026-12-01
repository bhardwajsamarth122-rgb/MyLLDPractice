package E_CommerceApplicationPractice1.GoodDesign.entity;

public class Order {
    private final Long orderId;
    private final double total;
    private final String email;

    public Order(Long orderId, double total, String email) {
        this.orderId = orderId;
        this.total = total;
        this.email = email;
    }

    public Long getOrderId() {
        return orderId;
    }

    public double getTotal() {
        return total;
    }

    public String getEmail() {
        return email;
    }
}
