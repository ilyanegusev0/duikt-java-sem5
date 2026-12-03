module order.processing {
    requires static lombok;
    requires order.storage;

    exports store.processing.services;
}