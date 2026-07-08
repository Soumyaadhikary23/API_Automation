package com.rebelfoods.eatsure.asserts.ordering;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

import io.qameta.allure.Step;
import io.restassured.response.Response;

public class VerifyOrderHistoryResponse extends VerifyResponse<VerifyOrderHistoryResponse> {

   public VerifyOrderHistoryResponse(Response response) {
        super(VerifyOrderHistoryResponse.class, response);
    }

    public static VerifyOrderHistoryResponse assertThat(Response response) {
        return new VerifyOrderHistoryResponse(response);
    }

    @Step("Validate message is: {expectedMessage}")
    public VerifyOrderHistoryResponse validateMessage(String expectedMessage) {

        String actualMessage = response.jsonPath().getString("message");
        softAssertions.assertThat(actualMessage)
        .describedAs("message")
        .isEqualTo(expectedMessage);
        
        return this;
    }

    @Step("Validate errorCode is: {expectedErrorCode}")
    public VerifyOrderHistoryResponse validateErrorCode(Integer expectedErrorCode) {

        Integer actualErrorCode = response.jsonPath().getInt("errorCode");
        softAssertions.assertThat(actualErrorCode)
        .describedAs("errorCode")
        .isEqualTo(expectedErrorCode);
        
        return this;
    }
}
