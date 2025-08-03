package com.jjuuuunn.study.productorderservice.order;

import com.jjuuuunn.study.productorderservice.ApiTest;
import com.jjuuuunn.study.productorderservice.order.application.service.OrderService;
import com.jjuuuunn.study.productorderservice.product.application.service.ProductService;
import com.jjuuuunn.study.productorderservice.product.ProductSteps;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import static org.assertj.core.api.Assertions.assertThat;

public class OrderApiTest extends ApiTest {
    @Autowired
    private OrderService orderService;
    @Autowired
    private ProductService productService;


    @Test
    void 상품주문() {
        ProductSteps.상품등록요청(ProductSteps.상품등록요청_생성());
        final var request = OrderSteps.상품주문요청_생성();

        final var response = OrderSteps.상품주문요청(request);

        assertThat(response.statusCode()).isEqualTo(HttpStatus.CREATED.value());
    }

}
