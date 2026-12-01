package E_CommerceApplicationPractice1.GoodDesign.interfaces;


import E_CommerceApplicationPractice1.GoodDesign.entity.Order;

public interface OrderRepository {
    public Order save(double total, String email);
    public Order find(Long id);
}
