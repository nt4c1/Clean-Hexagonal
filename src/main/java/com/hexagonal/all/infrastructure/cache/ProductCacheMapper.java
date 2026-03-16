package com.hexagonal.all.infrastructure.cache;

import com.hexagonal.all.domain.entity.Product;

public class ProductCacheMapper {

    public static ProductCacheModel toCache(Product product) {

        return new ProductCacheModel(
                (long) product.getId(),
                product.getName(),
                product.getPrice()
        );
    }

    public static Product fromCache(ProductCacheModel cache) {

        return new Product(
                Math.toIntExact(cache.getId()),
                cache.getName(),
                cache.getPrice()
        );
    }
}