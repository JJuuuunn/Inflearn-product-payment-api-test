package com.jjuuuunn.study.productorderservice.product;

import org.springframework.util.Assert;

record AddProduceRequest (
        String name,
        int price,
        DiscountPolicy discountPolicy
) {
}
