package com.jjuuuunn.study.productorderservice.product.adapter;

import com.jjuuuunn.study.productorderservice.product.domain.Product;
import com.jjuuuunn.study.productorderservice.product.ProductPort;
import org.springframework.stereotype.Component;

@Component
class ProductAdapter implements ProductPort {
    private ProductRepository productRepository;

    ProductAdapter(final ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void save(final Product product) {
        productRepository.save(product);
    }

    @Override
    public Product getProduct(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("상품을 찾을 수 없습니다. ID: " + productId));
    }
}
