package com.jjuuuunn.study.productorderservice.order;

import com.jjuuuunn.study.productorderservice.product.Product;


interface OrderPort {
    Product getProductById(Long productId);

    void save(Order order);
}
