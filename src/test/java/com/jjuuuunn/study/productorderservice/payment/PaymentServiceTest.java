package com.jjuuuunn.study.productorderservice.payment;

import com.jjuuuunn.study.productorderservice.order.OrderService;
import com.jjuuuunn.study.productorderservice.order.OrderSteps;
import com.jjuuuunn.study.productorderservice.product.ProductService;
import com.jjuuuunn.study.productorderservice.product.ProductSteps;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class PaymentServiceTest {
    @Autowired
    private PaymentService paymentService;
    @Autowired
    private ProductService productService;
    @Autowired
    private OrderService orderService;

    @Test
    void 상품주문() {
        productService.addProduct(ProductSteps.상품등록요청_생성());
        orderService.createOrder(OrderSteps.상품주문요청_생성());
        final PaymentRequest request = paymentSteps.주문결제요청_생성();

        paymentService.payment(request);
    }
}
