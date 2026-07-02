package com.rebelfoods.eatsure.asserts.storefront;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

import io.qameta.allure.Step;
import io.restassured.response.Response;
public class VerifyFreeProductsWithCategoriesResponse extends VerifyResponse<VerifyFreeProductsWithCategoriesResponse> {

    public VerifyFreeProductsWithCategoriesResponse(Response response) {
        super(VerifyFreeProductsWithCategoriesResponse.class, response);
    }

    public static VerifyFreeProductsWithCategoriesResponse assertThat(Response response) {
        return new VerifyFreeProductsWithCategoriesResponse(response);
    }

}
