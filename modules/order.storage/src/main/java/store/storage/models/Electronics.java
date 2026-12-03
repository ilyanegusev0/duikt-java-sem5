package store.storage.models;

import lombok.Getter;
import lombok.Setter;
import lombok.SuperBuilder;

@Getter
@Setter
@SuperBuilder
public class Electronics extends Product {

    public int warrantyMonths;


    @Override
    public String toString() {
        return super.toString() + """
                Category: %s
                Warranty: %d months
                """.formatted(this.getClass().getSimpleName(), warrantyMonths);
    }
}