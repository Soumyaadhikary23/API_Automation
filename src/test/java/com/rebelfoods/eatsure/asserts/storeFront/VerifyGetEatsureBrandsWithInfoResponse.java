package com.rebelfoods.eatsure.asserts.storefront;

import com.rebelfoods.eatsure.asserts.VerifyResponse;
import com.rebelfoods.eatsure.asserts.cart.VerifyCancellationPolicyResponse;

import io.qameta.allure.Step;
import io.restassured.response.Response;

public class VerifyGetEatsureBrandsWithInfoResponse extends VerifyResponse<VerifyGetEatsureBrandsWithInfoResponse> {

    public VerifyGetEatsureBrandsWithInfoResponse(Response response) {
        super(VerifyGetEatsureBrandsWithInfoResponse.class, response);
    }

    public static VerifyGetEatsureBrandsWithInfoResponse assertThat(Response response) {
        return new VerifyGetEatsureBrandsWithInfoResponse(response);
    }

    @Step("Validate code is: {expectedCode}")
    public VerifyGetEatsureBrandsWithInfoResponse validateCode(Integer expectedCode) {
        Integer actualCode = response.jsonPath().getInt("code");
        softAssertions.assertThat(actualCode)
                .describedAs("code")
                .isEqualTo(expectedCode);

        return this;
    }

    @Step("Validate message is: {expectedMessage}")
    public VerifyGetEatsureBrandsWithInfoResponse validateMessage(String expectedMessage) {
        String actualMessage = response.jsonPath().getString("message");
        softAssertions.assertThat(actualMessage)
                .describedAs("message")
                .isEqualTo(expectedMessage);

        return this;
    }

     @Step("Validate errorCode is: {expectedErrorCode}")
    public VerifyGetEatsureBrandsWithInfoResponse validateErrorCode(String expectedErrorCode) {
        String actualErrorCode = response.jsonPath().getString("errorCode");
        softAssertions.assertThat(actualErrorCode)
                .describedAs("errorCode")
                .isEqualTo(expectedErrorCode);

        return this;
    }
}
