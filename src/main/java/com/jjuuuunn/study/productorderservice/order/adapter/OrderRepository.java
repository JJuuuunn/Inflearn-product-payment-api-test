package com.jjuuuunn.study.productorderservice.order.adapter;

import com.jjuuuunn.study.productorderservice.order.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
