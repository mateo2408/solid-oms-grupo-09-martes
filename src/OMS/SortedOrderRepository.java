package OMS;

import java.util.Map;
import java.util.TreeMap;

public class SortedOrderRepository implements OrderRepository {
    private final Map<String, Order> orders = new TreeMap<>();

    @Override
    public void save(Order order) {
        orders.put(order.getId(), order);
    }

    @Override
    public Order find(String id) {
        if (id == null) {
            return null;
        }
        return orders.get(id);
    }
}
