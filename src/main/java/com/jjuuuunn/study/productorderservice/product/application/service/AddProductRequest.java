package com.jjuuuunn.study.productorderservice.product.application.service;

import com.jjuuuunn.study.productorderservice.product.domain.DiscountPolicy;

record AddProductRequest(
        String name,
        int price,
        DiscountPolicy discountPolicy
) {
}
