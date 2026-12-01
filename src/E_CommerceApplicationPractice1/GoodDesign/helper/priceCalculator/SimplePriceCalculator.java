package E_CommerceApplicationPractice1.GoodDesign.helper.priceCalculator;

import E_CommerceApplicationPractice1.GoodDesign.entity.CartItem;
import E_CommerceApplicationPractice1.GoodDesign.interfaces.IPriceCalculator;

import java.util.List;

public class SimplePriceCalculator implements IPriceCalculator {

    @Override
    public double calculateSubtotal(List<CartItem> items) {
        double subtotal = 0;

        for(CartItem item : items) {
            subtotal += (item.getPrice() * item.getQuantity());
        }

        return subtotal;
    }
}
