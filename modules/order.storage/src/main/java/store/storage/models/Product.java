package store.storage.models;


import lombok.Getter;
import lombok.Setter;
import lombok.SuperBuilder;

import java.util.UUID;

@Getter
@Setter
@SuperBuilder
public abstract class Product {

    private final String id = UUID.randomUUID().toString().substring(0, 8);

    private String name;
    private double price;


    @Override
    public String toString() {
        String header = "%s [%s]".formatted(name, id);
        String line = "-".repeat(header.length());

        return """
                %s
                %s
                Name: %s
                Price: $%.2f
                """.formatted(header, line, name, price);
    }
}