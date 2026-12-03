package store.storage.models;

import lombok.Getter;
import lombok.Setter;
import lombok.SuperBuilder;
import store.storage.enums.Size;

@Getter
@Setter
@SuperBuilder
public class Clothing extends Product {

    private Size size;


    @Override
    public String toString() {
        return super.toString() + """
                Category: %s
                Size: %s
                """.formatted(this.getClass().getSimpleName(), size);
    }
}