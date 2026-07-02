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

    @Step("Validate status is: {expectedStatus}")
    public VerifyFreeProductsWithCategoriesResponse validateStatus(String expectedStatus) {
        String actualStatus = response.jsonPath().getString("status");
        softAssertions.assertThat(actualStatus)
                .describedAs("status")
                .isEqualTo(expectedStatus);

        return this;
    }
    
    @Step("Validate message contains: {expectedMessage}")
    public VerifyFreeProductsWithCategoriesResponse validateMessage(String expectedMessage) {
        String actualMessage = response.jsonPath().getString("message");
        softAssertions.assertThat(actualMessage)
                .describedAs("message")
                .contains(expectedMessage);

        return this;
    }

    @Step("Validate error_code is: {expectedErrorCode}")
    public VerifyFreeProductsWithCategoriesResponse validateErrorCode(Integer expectedErrorCode) {
        Integer actualErrorCode = response.jsonPath().getInt("error_code");
        softAssertions.assertThat(actualErrorCode)
                .describedAs("error_code")
                .isEqualTo(expectedErrorCode);

        return this;
    }
}
