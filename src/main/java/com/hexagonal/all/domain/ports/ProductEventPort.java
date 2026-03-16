package com.hexagonal.all.domain.ports;

import com.hexagonal.all.domain.entity.Product;

public interface ProductEventPort {
    void publishProductCreated(Product product);
}
