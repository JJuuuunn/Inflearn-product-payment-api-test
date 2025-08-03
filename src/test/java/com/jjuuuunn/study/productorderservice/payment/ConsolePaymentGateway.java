package com.jjuuuunn.study.productorderservice.payment;

class ConsolePaymentGateway implements PaymentGateway {
    @Override
    public void excute(int price, String cardNumber) {
        System.out.println("결제 완료");
    }
}
