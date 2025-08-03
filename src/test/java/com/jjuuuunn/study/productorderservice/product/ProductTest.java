package com.jjuuuunn.study.productorderservice.product;

import com.jjuuuunn.study.productorderservice.product.domain.DiscountPolicy;
import com.jjuuuunn.study.productorderservice.product.domain.Product;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ProductTest {

    @Test
    void update() {
        Product product = new Product("상품명", 1000, DiscountPolicy.NONE);

        product.update("수정된 상품명", 2000, DiscountPolicy.NONE);

        assertThat(product.getName()).isEqualTo("수정된 상품명");
        assertThat(product.getPrice()).isEqualTo(2000);
    }

    @Test
    void none_discounted_product() {
        Product product = new Product("상품명", 1000, DiscountPolicy.FIX_1000_AMOUNT);

        int discountPrice = product.getDiscountPrice();

        assertThat(discountPrice).isEqualTo(0);
    }
}
