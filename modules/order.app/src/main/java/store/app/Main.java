package store.app;

import store.app.services.OrderGenerator;
import store.processing.services.OrderProcessor;
import store.storage.interfaces.OrderRepository;
import store.storage.models.Clothing;
import store.storage.models.Electronics;
import store.storage.models.Order;

import java.util.List;
import java.util.ServiceLoader;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {

        OrderRepository repository = ServiceLoader.load(OrderRepository.class)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("OrderRepository not found"));

        OrderProcessor<Electronics> electronicsProcessor = new OrderProcessor<>(repository);

        OrderProcessor<Clothing> clothingProcessor = new OrderProcessor<>(repository);

        List<Order<Electronics>> electronicsOrders = Stream.generate(OrderGenerator::generateElectronicsOrder)
                .limit(5)
                .toList();

        List<Order<Clothing>> clothingOrders = Stream.generate(OrderGenerator::generateClothingOrder)
                .limit(5)
                .toList();

        Runnable logger = new Runnable() {
            @Override
            public void run() {
                System.out.println("Order Management System has started");
            }
        };
        logger.run();

        ExecutorService executor = Executors.newFixedThreadPool(10);

        electronicsOrders.forEach(o -> executor.submit(() -> electronicsProcessor.process(o)));

        clothingOrders.forEach(o -> executor.submit(() -> clothingProcessor.process(o)));

        executor.submit(() -> electronicsProcessor.process(new Order<>()));

        executor.shutdown();

        System.out.println("\nSaved orders (" + repository.findAll().size() + " items):");
        repository.findAll().forEach(System.out::println);
    }
}
