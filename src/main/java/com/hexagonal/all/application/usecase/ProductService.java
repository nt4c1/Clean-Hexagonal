package com.hexagonal.all.application.usecase;

import com.hexagonal.all.domain.entity.Product;
import com.hexagonal.all.domain.ports.ProductCachePort;
import com.hexagonal.all.domain.ports.ProductEventPort;
import com.hexagonal.all.domain.ports.ProductRepositoryPort;
import com.hexagonal.all.infrastructure.cache.ProductCacheMapper;
import com.hexagonal.all.infrastructure.cache.ProductCacheModel;

import jakarta.inject.Singleton;

@Singleton
public class ProductService {

    private final ProductRepositoryPort repository;
    private final ProductEventPort event;
    private final ProductCachePort cache;

    public ProductService(ProductRepositoryPort repository,
                          ProductEventPort event,
                          ProductCachePort cache) {

        this.repository = repository;
        this.event = event;
        this.cache = cache;
    }

    public void createProduct(Product product) {

        Product saved = repository.save(product);

        // Convert domain → cache DTO
        ProductCacheModel cacheModel =
                ProductCacheMapper.toCache(saved);

        cache.set(
                "product:" + saved.getId(),
                cacheModel,
                800
        );

        event.publishProductCreated(saved);
    }
}