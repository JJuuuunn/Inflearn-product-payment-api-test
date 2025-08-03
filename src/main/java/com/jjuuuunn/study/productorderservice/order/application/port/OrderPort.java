package com.jjuuuunn.study.productorderservice.order.application.port;

import com.jjuuuunn.study.productorderservice.order.domain.Order;
import com.jjuuuunn.study.productorderservice.product.domain.Product;


interface OrderPort {
    Product getProductById(Long productId);

    void save(Order order);
}
