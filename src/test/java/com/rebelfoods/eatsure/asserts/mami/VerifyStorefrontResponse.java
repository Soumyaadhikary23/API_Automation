package com.rebelfoods.eatsure.asserts.mami;

import com.rebelfoods.eatsure.asserts.VerifyResponse;
import com.rebelfoods.eatsure.asserts.cart.VerifyCancellationPolicyResponse;
import com.rebelfoods.eatsure.asserts.mami.VerifyStorefrontResponse;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class VerifyStorefrontResponse extends VerifyResponse<VerifyStorefrontResponse>{

    public VerifyStorefrontResponse(Response response) {
        super(VerifyStorefrontResponse.class, response);
    }

    public static VerifyStorefrontResponse assertThat(Response response) {
        return new VerifyStorefrontResponse(response);
    }

    @Step("Validate code is: {expectedCode}")
    public VerifyStorefrontResponse validateCode(Integer expectedCode) {
        Integer actualCode = response.jsonPath().getInt("code");
        softAssertions.assertThat(actualCode)
                .describedAs("code")
                .isEqualTo(expectedCode);

        return this;
    }

    @Step("Validate message is: {expectedMessage}")
    public VerifyStorefrontResponse validateMessage(String expectedMessage) {
        String actualMessage = response.jsonPath().getString("message");
        softAssertions.assertThat(actualMessage)
                .describedAs("message")
                .isEqualTo(expectedMessage);

        return this;
    }
}
