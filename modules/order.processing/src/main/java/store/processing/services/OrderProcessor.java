package store.processing.services;

import lombok.AllArgsConstructor;
import store.storage.exceptions.InvalidOrderDataException;
import store.storage.interfaces.OrderRepository;
import store.storage.models.Order;
import store.storage.models.Product;

@AllArgsConstructor
public class OrderProcessor<T extends Product> {

    private final OrderRepository repository;


    public void process(Order<T> order) {
        try {
            if (validate(order)) {
                System.out.println("[%s] Order #%s is being processed..."
                        .formatted(Thread.currentThread().getName(), order.getId()));
                repository.save(order);
            }
        } catch (InvalidOrderDataException e) {
            System.err.println(e.getMessage());
        }
    }

    private boolean validate(Order<T> order) {
        if (order == null)
            throw new InvalidOrderDataException("Order cannot be null");

        if (order.getProducts().isEmpty())
            throw new InvalidOrderDataException("Order #" + order.getId() + " has no products");

        for (Product product : order.getProducts().keySet()) {
            if (product == null)
                throw new InvalidOrderDataException("Order #" + order.getId() + " contains null products");

            if (product.getPrice() < 0)
                throw new InvalidOrderDataException("Product #" + product.getId() + " has negative price");
        }

        return true;
    }
}
