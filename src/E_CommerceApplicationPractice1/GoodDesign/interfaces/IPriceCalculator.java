package E_CommerceApplicationPractice1.GoodDesign.interfaces;

import E_CommerceApplicationPractice1.GoodDesign.entity.CartItem;

import java.util.List;

public interface IPriceCalculator {
    public double calculateSubtotal(List<CartItem> items);
}
