package com.jjuuuunn.study.productorderservice.product.domain;

public enum DiscountPolicy {
    NONE {
        @Override
        int applyDiscount(final int price) {
            return price; // No discount applied
        }
    },
    FIX_1000_AMOUNT {
        @Override
        int applyDiscount(final int price) {
            return Math.max(price - 1000, 0); // Fixed discount of 1000
        }
    };

    abstract int applyDiscount(final int price);
}
