module order.app {
    requires javafaker;
    requires java.sql;
    requires order.storage;
    requires order.processing;

    uses store.storage.interfaces.OrderRepository;
}