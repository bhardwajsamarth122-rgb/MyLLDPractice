package E_CommerceApplicationPractice1.GoodDesign.helper.discountCalculator;

import E_CommerceApplicationPractice1.GoodDesign.interfaces.DiscountPolicy;

import java.util.List;

public class DiscountCalculator {
    List<DiscountPolicy> discounts;

    public DiscountCalculator(List<DiscountPolicy> discounts) {
        this.discounts = discounts;
    }

    public double calculateDiscount(String coupon, double amount) {
        for(DiscountPolicy discountPolicy: discounts) {
            if(discountPolicy.supports(coupon)) {
                return discountPolicy.calculateDiscount(amount);
            }
        }
        return 0;
    }
}
