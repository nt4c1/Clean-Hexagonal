package com.hexagonal.all.mockito.functionaltest;

import com.hexagonal.all.application.usecase.ProductService;
import com.hexagonal.all.domain.entity.Product;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

@MicronautTest
public class ProductServiceFunctionalTest {

    @Inject
    ProductService productService;

    @Test
    public void createProduct() {
        Product product = new Product();
        /*product.setId(5);*/
        product.setName("Test Product");
        product.setPrice(200.03);

        productService.createProduct(product);
    }
}
