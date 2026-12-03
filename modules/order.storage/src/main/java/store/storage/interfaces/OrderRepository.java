package store.storage.interfaces;

import store.storage.models.Order;

import java.util.List;

public interface OrderRepository {

    void save(Order<?> order);

    List<Order<?>> findAll();
}
