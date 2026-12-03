package store.storage.internal;

import store.storage.interfaces.OrderRepository;
import store.storage.models.Order;

import java.util.ArrayList;
import java.util.List;

public class InMemoryOrderRepository implements OrderRepository {

    private final List<Order<?>> orders = new ArrayList<>();

    @Override
    public void save(Order<?> order) {
        orders.add(order);
    }

    @Override
    public List<Order<?>> findAll() {
        return orders;
    }
}
