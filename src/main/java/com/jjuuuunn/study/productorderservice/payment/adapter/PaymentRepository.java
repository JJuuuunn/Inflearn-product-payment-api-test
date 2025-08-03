package com.jjuuuunn.study.productorderservice.payment.adapter;

import com.jjuuuunn.study.productorderservice.payment.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

interface PaymentRepository extends JpaRepository<Payment, Long> {
}
