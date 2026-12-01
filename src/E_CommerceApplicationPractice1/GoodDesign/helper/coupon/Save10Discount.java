package E_CommerceApplicationPractice1.GoodDesign.helper.coupon;

import E_CommerceApplicationPractice1.GoodDesign.interfaces.DiscountPolicy;

public class Save10Discount implements DiscountPolicy {

    @Override
    public boolean supports(String couponCode) {
        return "SAVE10".equals(couponCode);
    }

    @Override
    public double calculateDiscount(double subtotal) {
        return subtotal * 0.10;
    }
}
