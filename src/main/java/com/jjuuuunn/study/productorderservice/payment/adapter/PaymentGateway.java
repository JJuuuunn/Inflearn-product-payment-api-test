package com.jjuuuunn.study.productorderservice.payment.adapter;


interface PaymentGateway {
    void excute(int price, String cardNumber);
}
