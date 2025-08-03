package com.jjuuuunn.study.productorderservice.product;

import com.jjuuuunn.study.productorderservice.product.application.service.AddProductRequest;
import com.jjuuuunn.study.productorderservice.product.application.service.UpdateProductRequest;
import com.jjuuuunn.study.productorderservice.product.domain.DiscountPolicy;
import io.restassured.RestAssured;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import org.springframework.http.MediaType;

public class ProductSteps {
    public static ExtractableResponse<Response> 상품등록요청(final AddProductRequest request) {
        return RestAssured.given().log().all()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(request)
                .when()
                .post("/products")
                .then()
                .log().all().extract();
    }

    public static AddProductRequest 상품등록요청_생성() {
        final String name = "상품명";
        final int price = 1000;
        final DiscountPolicy discountPolicy = DiscountPolicy.NONE;
        return new AddProductRequest(name, price, discountPolicy);
    }

    public static ExtractableResponse<Response> 상품수정요청_생성(long productId) {
        return RestAssured.given().log().all()
                .pathParam("productId", productId)
                .when()
                .get("/products/{productId}")
                .then()
                .log().all()
                .extract();
    }

    public static UpdateProductRequest 상품수정요청_생성() {
        return new UpdateProductRequest(
                "수정된 상품명",
                2000,
                DiscountPolicy.NONE
        );
    }

    public static ExtractableResponse<Response> 상품수정요청() {
        final ExtractableResponse<Response> response = RestAssured.given().log().all()
                .contentType("application/json")
                .body(상품수정요청_생성())
                .when()
                .patch("/products/{productId}", 1L)
                .then()
                .log().all()
                .extract();
        return response;
    }
}
