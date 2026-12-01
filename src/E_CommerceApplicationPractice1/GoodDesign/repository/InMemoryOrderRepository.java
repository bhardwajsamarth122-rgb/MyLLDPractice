package E_CommerceApplicationPractice1.GoodDesign.repository;

import E_CommerceApplicationPractice1.GoodDesign.entity.Order;
import E_CommerceApplicationPractice1.GoodDesign.interfaces.OrderRepository;

import java.util.HashMap;
import java.util.Map;

public class InMemoryOrderRepository implements OrderRepository {
    private final Map<Long, Order> orders = new HashMap<>();
    private Long nextId = 1L;
    @Override
    public Order save(double total, String email) {
        Order order = new Order(nextId++, total, email);
        orders.put(order.getOrderId(), order);

        System.out.println("Order Saved:" + order.getOrderId());
        return order;
    }
    @Override
    public Order find(Long id) {
        return orders.get(id);
    }
}
