package store.app.services;

import com.github.javafaker.Faker;
import store.storage.enums.Size;
import store.storage.models.Clothing;
import store.storage.models.Electronics;
import store.storage.models.Order;

public class OrderGenerator {

    private static final int MIN_PRODUCTS = 1;
    private static final int MAX_PRODUCTS = 5;

    private static final Faker faker = new Faker();


    public static Order<Electronics> generateElectronicsOrder() {
        Order<Electronics> order = new Order<>();

        int productsCount = faker.number().numberBetween(MIN_PRODUCTS, MAX_PRODUCTS);
        for (int i = 0; i < productsCount; i++) {
            Electronics product = Electronics.builder()
                    .name(faker.commerce().productName())
                    .price(faker.number().randomDouble(2, 50, 500))
                    .warrantyMonths(faker.options().option(12, 24, 36))
                    .build();

            order.addProduct(product, faker.number().numberBetween(1, 3));
        }

        return order;
    }

    public static Order<Clothing> generateClothingOrder() {
        Order<Clothing> order = new Order<>();

        int productsCount = faker.number().numberBetween(MIN_PRODUCTS, MAX_PRODUCTS);
        for (int i = 0; i < productsCount; i++) {
            Clothing product = Clothing.builder()
                    .name(capitalize(faker.commerce().color()) + " " + faker.commerce().material() + faker.options().option(" Shirt", " Jacket", " Pants", " Shorts"))
                    .price(faker.number().randomDouble(2, 10, 100))
                    .size(faker.options().option(Size.class))
                    .build();

            order.addProduct(product, faker.number().numberBetween(1, 3));
        }

        return order;
    }

    private static String capitalize(String str) {
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }
}