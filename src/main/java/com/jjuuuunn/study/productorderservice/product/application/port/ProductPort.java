package com.jjuuuunn.study.productorderservice.product.application.port;

import com.jjuuuunn.study.productorderservice.product.domain.Product;

interface ProductPort {
    void save(final Product product);

    Product getProduct(Long productId);
}
