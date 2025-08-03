package com.jjuuuunn.study.productorderservice.payment;

import com.jjuuuunn.study.productorderservice.order.Order;
import com.jjuuuunn.study.productorderservice.product.DiscountPolicy;
import com.jjuuuunn.study.productorderservice.product.Product;
import org.springframework.stereotype.Component;

@Component
class PaymentAdapter implements PaymentPort {
    private final PaymentGateway paymentGateway;
    private final PaymentRepository paymentRepository;

    PaymentAdapter(PaymentGateway paymentGateway, PaymentRepository paymentRepository) {
        this.paymentGateway = paymentGateway;
        this.paymentRepository = paymentRepository;
    }

    @Override
    public Order getOrder(Long orderId) {
        // Mock implementation for testing
        return new Order(new Product("Test Product", 1000, DiscountPolicy.NONE), 2);
    }

    @Override
    public void pay(int price, String cardNumber) {
        paymentGateway.excute(price, cardNumber);
    }

    @Override
    public void save(Payment payment) {
        paymentRepository.save(payment);
    }
}
