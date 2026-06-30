package com.rebelfoods.eatsure.asserts.customer;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import lombok.extern.slf4j.Slf4j;

import com.rebelfoods.eatsure.asserts.VerifyResponse;
import com.rebelfoods.eatsure.asserts.cart.VerifyCancellationPolicyResponse;

@Slf4j
public class VerifyGetAllAddressesResponse extends VerifyResponse<VerifyGetAllAddressesResponse> {

     public VerifyGetAllAddressesResponse(Response response) {
        super(VerifyGetAllAddressesResponse.class, response);
    }

    public static VerifyGetAllAddressesResponse assertThat(Response response) {
        return new VerifyGetAllAddressesResponse(response);
    }

    @Step("Validate message is: {expectedMessage}")
    public VerifyGetAllAddressesResponse validateMessage(String expectedMessage) {
        String actualMessage = response.jsonPath().getString("message");
        softAssertions.assertThat(actualMessage)
                .describedAs("message")
                .isEqualTo(expectedMessage);

        return this;
    }

     @Step("Validate errorCode is: {expectedErrorCode}")
    public VerifyGetAllAddressesResponse validateErrorCode(Integer expectedErrorCode) {
        Integer actualErrorCode = response.jsonPath().getInt("errorCode");
        softAssertions.assertThat(actualErrorCode)
                .describedAs("errorCode")
                .isEqualTo(expectedErrorCode);

        return this;
    }
}
