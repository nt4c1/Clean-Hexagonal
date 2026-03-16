package com.hexagonal.all.infrastructure.grpc;

import com.hexagonal.all.application.usecase.ProductService;
import com.hexagonal.all.domain.entity.Product;
import com.hexagonal.proto.ProductRequest;
import com.hexagonal.proto.ProductResponse;
import com.hexagonal.proto.ProductServiceGrpc;
import io.grpc.stub.StreamObserver;
import io.micronaut.grpc.annotation.GrpcService;

@GrpcService
public class ProductGrpcService extends ProductServiceGrpc.ProductServiceImplBase {

    private final ProductService productService;

    public ProductGrpcService(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public void createProduct(ProductRequest request,
                              StreamObserver<ProductResponse> responseObserver) {

        Product product =
                new Product(request.getId(), request.getName(), request.getPrice());

        productService.createProduct(product);

        ProductResponse response =
                ProductResponse.newBuilder()
                        .setMessage("Product created")
                        .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}