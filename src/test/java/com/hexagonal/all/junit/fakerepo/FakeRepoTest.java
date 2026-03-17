package com.hexagonal.all.junit.fakerepo;

import com.hexagonal.all.domain.entity.Product;
import com.hexagonal.all.domain.ports.ProductRepositoryPort;

import java.util.List;
import java.util.Optional;

public class FakeRepoTest implements ProductRepositoryPort {

    Product savedProduct;
    @Override
    public Product save(Product product) {
        this.savedProduct = product;
        return product;
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Product> findAll() {
        return List.of();
    }
}
