package com.rebelfoods.eatsure.asserts.d2c;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import lombok.extern.slf4j.Slf4j;

import com.rebelfoods.eatsure.asserts.VerifyResponse;
import com.rebelfoods.eatsure.asserts.customer.VerifyGetAllAddressesResponse;

@Slf4j
public class VerifyGetD2CBrandConfigResponse extends VerifyResponse<VerifyGetD2CBrandConfigResponse> {

    public VerifyGetD2CBrandConfigResponse(Response response) {
        super(VerifyGetD2CBrandConfigResponse.class, response);
    }

    public static VerifyGetD2CBrandConfigResponse assertThat(Response response) {
        return new VerifyGetD2CBrandConfigResponse(response);
    }

     @Step("Validate message is: {expectedMessage}")
    public VerifyGetD2CBrandConfigResponse validateMessage(String expectedMessage) {
        String actualMessage = response.jsonPath().getString("message");
        softAssertions.assertThat(actualMessage)
                .describedAs("message")
                .isEqualTo(expectedMessage);

        return this;
    }
}
