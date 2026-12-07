package OMS;

public interface OrderRepository {
    void save(Order order);

    /**
     * Returns the order with this ID, or null when no such order is stored.
     */
    Order find(String id);
}
