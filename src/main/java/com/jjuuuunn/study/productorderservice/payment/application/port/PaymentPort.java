package com.jjuuuunn.study.productorderservice.payment.application.port;

import com.jjuuuunn.study.productorderservice.order.domain.Order;
import com.jjuuuunn.study.productorderservice.payment.domain.Payment;

interface PaymentPort {
    Order getOrder(Long orderId);

    void pay(int price, String cardNumber);

    void save(Payment payment);
}
