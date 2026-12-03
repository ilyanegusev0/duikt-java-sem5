package store.storage.models;

import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringJoiner;
import java.util.UUID;

@Getter
public class Order<T extends Product> {

    private final String id = UUID.randomUUID().toString().substring(0, 8);
    private final Map<T, Integer> products = new LinkedHashMap<>();


    public void addProduct(T product, int quantity) {
        if (quantity <= 0)
            throw new IllegalArgumentException("Product quantity must be positive");

        products.merge(product, quantity, Integer::sum);
    }

    public double getTotalPrice() {
        return products.entrySet().stream()
                .mapToDouble(e -> e.getKey().getPrice() * e.getValue())
                .sum();
    }

    public double getTotalPrice(T product) {
        Integer qty = products.get(product);

        return qty != null
                ? product.getPrice() * qty
                : 0.0;
    }

    @Override
    public String toString() {
        String header = "Order #%s".formatted(id);
        String line = "-".repeat(header.length());

        StringJoiner items = new StringJoiner("\n");
        products.forEach((p, q) ->
                items.add(" - %s | Quantity: %d | Total: %.2f"
                        .formatted(p.getName(), q, getTotalPrice(p))));

        return """
                %s
                %s
                Total: $%.2f
                
                Products:
                %s
                %s
                """.formatted(header, line, getTotalPrice(), items, line);
    }
}