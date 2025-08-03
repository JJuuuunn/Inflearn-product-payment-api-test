package com.jjuuuunn.study.productorderservice.payment;

import com.jjuuuunn.study.productorderservice.order.Order;

interface PaymentPort {
    Order getOrder(Long orderId);

    void pay(int price, String cardNumber);

    void save(Payment payment);
}
