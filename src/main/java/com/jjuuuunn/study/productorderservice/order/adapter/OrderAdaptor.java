package com.jjuuuunn.study.productorderservice.order.adapter;

import com.jjuuuunn.study.productorderservice.order.application.port.OrderPort;
import com.jjuuuunn.study.productorderservice.order.domain.Order;
import com.jjuuuunn.study.productorderservice.product.domain.Product;
import com.jjuuuunn.study.productorderservice.product.adapter.ProductRepository;
import org.springframework.stereotype.Component;

@Component
class OrderAdaptor implements OrderPort {
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    private OrderAdaptor(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public Product getProductById(Long aLong) {
        return productRepository.findById(aLong)
                .orElseThrow(() -> new IllegalArgumentException("상품을 찾을 수 없습니다. ID: " + aLong));
    }

    @Override
    public void save(Order order) {
        orderRepository.save(order);
    }
}
