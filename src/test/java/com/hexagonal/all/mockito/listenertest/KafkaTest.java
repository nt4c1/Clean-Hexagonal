package com.hexagonal.all.mockito.listenertest;

import com.hexagonal.all.domain.entity.Product;
import com.hexagonal.all.domain.ports.ProductEventPort;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

@MicronautTest
public class KafkaTest {

    @Inject
    ProductEventPort productEventPort;

    @Test
    public void testKafka() {
        Product product = new Product();
        product.setName("Test Product");
        productEventPort.publishProductCreated(product);
    }
}
