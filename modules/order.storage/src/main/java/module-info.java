module order.storage {
    requires static lombok;

    exports store.storage.enums;
    exports store.storage.exceptions;
    exports store.storage.interfaces;
    exports store.storage.models;

    provides store.storage.interfaces.OrderRepository
            with store.storage.internal.InMemoryOrderRepository;
}