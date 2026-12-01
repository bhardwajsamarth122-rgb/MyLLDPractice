package E_CommerceApplicationPractice1.GoodDesign.interfaces;

public interface DiscountPolicy {
    public boolean supports(String couponCode);
    public double calculateDiscount(double subtotal);
}
