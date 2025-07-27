package com.jjuuuunn.study.productorderservice.order;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
class OrderRepository {
    private final Map<Long, Order> persistance = new HashMap<>();
    private Long sequence = 0L;

    public void save(Order order) {
        order.assingId(++sequence);
        persistance.put(order.getId(), order);
    }
}
