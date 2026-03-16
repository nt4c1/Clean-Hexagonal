package com.hexagonal.all.infrastructure.persistence;

import com.hexagonal.all.domain.entity.Product;
import io.micronaut.data.annotation.Repository;
import io.micronaut.data.repository.CrudRepository;

@Repository
public interface ProductRepository extends CrudRepository<ProductEntity, Integer> {
}
