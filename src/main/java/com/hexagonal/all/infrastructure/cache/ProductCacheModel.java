package com.hexagonal.all.infrastructure.cache;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public class ProductCacheModel {

    private Long id;
    private String name;
    private double price;

    public ProductCacheModel() {}

    public ProductCacheModel(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
}