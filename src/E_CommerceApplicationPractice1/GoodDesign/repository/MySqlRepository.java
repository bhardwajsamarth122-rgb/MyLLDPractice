package E_CommerceApplicationPractice1.GoodDesign.repository;

import E_CommerceApplicationPractice1.GoodDesign.entity.Order;
import E_CommerceApplicationPractice1.GoodDesign.interfaces.OrderRepository;

public class MySqlRepository implements OrderRepository {

    // just mimicking it !
    @Override
    public Order save(double total, String email) {
        return null;
    }

    @Override
    public Order find(Long id) {
        return null;
    }
}
