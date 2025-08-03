package com.jjuuuunn.study.productorderservice.payment;

public class paymentSteps {
    public static PaymentRequest 주문결제요청_생성() {
        final Long orderId = 1L;
        final String cardNumber = "1234-5678-9012-3456";
        return new PaymentRequest(orderId, cardNumber);
    }
}
