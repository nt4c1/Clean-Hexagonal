package com.hexagonal.all.junit;

import com.hexagonal.all.application.usecase.ProductService;
import com.hexagonal.all.domain.entity.Product;
import com.hexagonal.all.junit.fakecache.FakeCacheTest;
import com.hexagonal.all.junit.fakeevent.FakeEventTest;
import com.hexagonal.all.junit.fakerepo.FakeRepoTest;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductServiceJunitTest {

    @Test
    void CreateProduct(){
        FakeRepoTest repo =  new FakeRepoTest();
        FakeCacheTest cache = new FakeCacheTest();
        FakeEventTest event = new FakeEventTest();

        ProductService service = new ProductService(repo,event,cache);

        Product product = new Product();
        product.setId(1);
        product.setName("Product Name");
        product.setPrice(123.25);

        service.createProduct(product);

        assertEquals(product,repo.save(product));
        assertEquals("product:1",cache.key);
        assertEquals(product,event.publishedProduct);

    }
}
