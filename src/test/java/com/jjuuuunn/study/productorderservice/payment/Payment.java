package com.jjuuuunn.study.productorderservice.payment;

import com.jjuuuunn.study.productorderservice.order.Order;
import org.springframework.util.Assert;

class Payment {
    private Long id;
    private Order order;
    private String cardNumber;

    public Payment(Order order, String cardNumber) {
        Assert.notNull(order, "Order must not be null");
        Assert.hasText(cardNumber, "Card number must not be empty");
        this.order = order;
        this.cardNumber = cardNumber;
    }

    public Long getId() {
        return id;
    }

    public int getPrice() {
        return order.getTotalPrice();
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void assignId(Long id) {
        this.id = id;
    }
}
