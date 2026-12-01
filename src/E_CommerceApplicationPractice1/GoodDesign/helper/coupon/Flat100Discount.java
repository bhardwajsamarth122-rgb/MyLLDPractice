package E_CommerceApplicationPractice1.GoodDesign.helper.coupon;

import E_CommerceApplicationPractice1.GoodDesign.interfaces.DiscountPolicy;

public class Flat100Discount implements DiscountPolicy {
    @Override
    public boolean supports(String couponCode) {
        return "FLAT100".equals(couponCode);
    }

    @Override
    public double calculateDiscount(double subtotal) {
        return subtotal - 100;
    }
}
