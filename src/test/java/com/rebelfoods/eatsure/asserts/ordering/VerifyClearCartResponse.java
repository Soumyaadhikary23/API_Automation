package com.rebelfoods.eatsure.asserts.ordering;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

import io.qameta.allure.Step;
import io.restassured.response.Response;

public class VerifyClearCartResponse extends VerifyResponse<VerifyClearCartResponse> {

    public VerifyClearCartResponse(Response response) {
        super(VerifyClearCartResponse.class, response);
    }

    public static VerifyClearCartResponse assertThat(Response response) {
        return new VerifyClearCartResponse(response);
    }

    @Step("Validate customer_id is: {expectedCustomerId}")
    public VerifyClearCartResponse validateCustomerId(Long expectedCustomerId) {

        Long actualCustomerId = response.jsonPath().getLong("customer_id");
        softAssertions.assertThat(actualCustomerId)
        .describedAs("customer_id")
        .isEqualTo(expectedCustomerId);

        return this;
    }

    @Step("Validate authenticated_customer_id is: {expectedAuthenticatedCustomerId}")
    public VerifyClearCartResponse validateAuthenticatedCustomerId(Long expectedAuthenticatedCustomerId) {

        Long actualAuthenticatedCustomerId = response.jsonPath().getLong("authenticated_customer_id");
        softAssertions.assertThat(actualAuthenticatedCustomerId)
        .describedAs("authenticated_customer_id")
        .isEqualTo(expectedAuthenticatedCustomerId);
        
        return this;
    }

    @Step("Validate message is: {expectedMessage}")
    public VerifyClearCartResponse validateMessage(String expectedMessage) {

        String actualMessage = response.jsonPath().getString("message");
        softAssertions.assertThat(actualMessage)
        .describedAs("message")
        .isEqualTo(expectedMessage);
        
        return this;
    }

     @Step("Validate errorCode is: {expectedErrorCode}")
    public VerifyClearCartResponse validateErrorCode(Integer expectedErrorCode) {

        Integer actualErrorCode = response.jsonPath().getInt("errorCode");
        softAssertions.assertThat(actualErrorCode)
        .describedAs("errorCode")
        .isEqualTo(expectedErrorCode);
        
        return this;
    }
}
