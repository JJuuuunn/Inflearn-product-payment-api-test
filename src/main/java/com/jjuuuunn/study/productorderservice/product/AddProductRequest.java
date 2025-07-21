package com.jjuuuunn.study.productorderservice.product;

record AddProductRequest(
        String name,
        int price,
        DiscountPolicy discountPolicy
) {
}
