package com.hexagonal.all.infrastructure.kafka;

import com.hexagonal.all.domain.ports.ProductCachePort;
import io.micronaut.configuration.kafka.annotation.KafkaListener;
import io.micronaut.configuration.kafka.annotation.Topic;

@KafkaListener(groupId = "product-group")
public class ProductCreatedListener {

    private final ProductCachePort cache;

    public ProductCreatedListener(ProductCachePort cache) {
        this.cache = cache;
    }

    @Topic("Product-Created")
    public void receive(String message) {

        System.out.println("Received product event: " + message);

        processProduct(message);
    }

    private void processProduct(String message) {

        System.out.println("Processing product event...");
        Long count = cache.increment("analytic:product-created", 800);
        message = "Product created: " + count;
        System.out.println(message);
        System.out.println("Product processed successfully");
    }
}