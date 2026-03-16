package com.hexagonal.all.infrastructure.kafka;

import com.hexagonal.all.domain.entity.Product;
import com.hexagonal.all.domain.ports.ProductEventPort;
import jakarta.inject.Singleton;

@Singleton
public class KafkaEventAdapter implements ProductEventPort {

    private final ProductProducer producer;

    public KafkaEventAdapter(ProductProducer producer) {
        this.producer = producer;
    }

    @Override
    public void publishProductCreated(Product product) {
        producer.send(product.getName());
    }
}