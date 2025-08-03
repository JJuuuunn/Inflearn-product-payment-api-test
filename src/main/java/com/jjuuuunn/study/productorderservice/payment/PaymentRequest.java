package com.jjuuuunn.study.productorderservice.payment;

import org.springframework.util.Assert;

record PaymentRequest(Long orderId, String cardNumber) {

    public PaymentRequest {
        Assert.notNull(orderId, "Order ID must not be null");
        Assert.hasText(cardNumber, "Card number must not be empty");
    }
}
