package com.jjuuuunn.study.productorderservice.product;

import org.springframework.stereotype.Component;

@Component
class ProductService {
    private final ProductPort productPort;

    public ProductService(final ProductPort productPort) {
        this.productPort = productPort;
    }

    public void addProduct(AddProduceRequest request) {
        final Product product = new Product(
                request.name(),
                request.price(),
                request.discountPolicy()
        );

        productPort.save(product);
    }
}
