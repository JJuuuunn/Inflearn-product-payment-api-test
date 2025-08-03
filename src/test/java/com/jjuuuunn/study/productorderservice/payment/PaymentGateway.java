package com.jjuuuunn.study.productorderservice.payment;


interface PaymentGateway {
    void excute(int price, String cardNumber);
}
