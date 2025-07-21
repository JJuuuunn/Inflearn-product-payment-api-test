package com.jjuuuunn.study.productorderservice.product;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void update() {
        Product product = new Product("상품명", 1000, DiscountPolicy.NONE);

        product.update("수정된 상품명", 2000, DiscountPolicy.NONE);

        assertThat(product.getName()).isEqualTo("수정된 상품명");
        assertThat(product.getPrice()).isEqualTo(2000);
    }
}
