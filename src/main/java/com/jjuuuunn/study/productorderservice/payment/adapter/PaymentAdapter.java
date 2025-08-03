package com.jjuuuunn.study.productorderservice.payment.adapter;

import com.jjuuuunn.study.productorderservice.order.domain.Order;
import com.jjuuuunn.study.productorderservice.order.adapter.OrderRepository;
import com.jjuuuunn.study.productorderservice.payment.Payment;
import com.jjuuuunn.study.productorderservice.payment.PaymentPort;
import org.springframework.stereotype.Component;

@Component
class PaymentAdapter implements PaymentPort {
    private final PaymentGateway paymentGateway;
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    PaymentAdapter(PaymentGateway paymentGateway, PaymentRepository paymentRepository, OrderRepository orderRepository) {
        this.paymentGateway = paymentGateway;
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public Order getOrder(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found with id: " + orderId));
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
