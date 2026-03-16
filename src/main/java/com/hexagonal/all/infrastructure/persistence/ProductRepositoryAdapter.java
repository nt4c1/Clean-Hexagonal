package com.hexagonal.all.infrastructure.persistence;

import com.hexagonal.all.domain.entity.Product;
import com.hexagonal.all.domain.ports.ProductRepositoryPort;
import jakarta.inject.Singleton;

import java.util.List;
import java.util.Optional;

@Singleton
public class ProductRepositoryAdapter implements ProductRepositoryPort {

    private final ProductRepository repo;

    public ProductRepositoryAdapter(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public Product save(Product product) {

        ProductEntity entity = new ProductEntity();
        entity.setName(product.getName());
        entity.setPrice(product.getPrice());
        entity.setId(product.getId());
        ProductEntity saved = repo.save(entity);

        return new Product(saved.getId(), saved.getName(), saved.getPrice());
    }

    @Override
    public Optional<Product> findById(Long id) {

        ProductEntity saved = repo.findById(Math.toIntExact(id)).orElse(null);
        assert saved != null;
        return Optional.of(new Product(saved.getId(), saved.getName(), saved.getPrice()));
    }

    @Override
    public List<Product> findAll() {
        ProductEntity saved = repo.findAll().getFirst();
        return List.of(new Product(saved.getId(), saved.getName(), saved.getPrice()));
    }
}
