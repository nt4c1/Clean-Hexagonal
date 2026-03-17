package com.hexagonal.all.junit.fakeevent;

import com.hexagonal.all.domain.entity.Product;
import com.hexagonal.all.domain.ports.ProductEventPort;

public class FakeEventTest implements ProductEventPort {
    public Product publishedProduct;
    @Override
    public void publishProductCreated(Product product) {
        this.publishedProduct = product;
    }
}
