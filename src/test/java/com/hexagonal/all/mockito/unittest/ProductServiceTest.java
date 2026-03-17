package com.hexagonal.all.mockito.unittest;

import com.hexagonal.all.application.usecase.ProductService;
import com.hexagonal.all.domain.entity.Product;
import com.hexagonal.all.domain.ports.ProductCachePort;
import com.hexagonal.all.domain.ports.ProductEventPort;
import com.hexagonal.all.domain.ports.ProductRepositoryPort;
import com.hexagonal.all.infrastructure.cache.ProductCacheModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class ProductServiceTest {

    private ProductRepositoryPort productRepositoryPort;
    private ProductCachePort productCachePort;
    private ProductEventPort productEventPort;
    private ProductService productService;

    @BeforeEach
    void setUp() {
        productRepositoryPort = Mockito.mock(ProductRepositoryPort.class);
        productCachePort = Mockito.mock(ProductCachePort.class);
        productEventPort = Mockito.mock(ProductEventPort.class);

        productService = new ProductService(
                productRepositoryPort,
                productEventPort,
                productCachePort
        );
    }

    @Test
    void createProduct() {

        Product product = new Product();
        product.setId(1);
        product.setName("product");
        product.setPrice(800);

        when(productRepositoryPort.save(product)).thenReturn(product);

        productService.createProduct(product);

        verify(productRepositoryPort).save(product);

        verify(productEventPort).publishProductCreated(product);

        verify(productCachePort).set(
                Mockito.eq("product:1"),
                Mockito.any(ProductCacheModel.class),
                Mockito.eq(800L)
        );
    }
}