package com.hexagonal.all.infrastructure.kafka;

import io.micronaut.configuration.kafka.annotation.KafkaClient;
import io.micronaut.configuration.kafka.annotation.Topic;

@KafkaClient
public interface ProductProducer {
    @Topic("Product-Created")
    void send(String product);
}
