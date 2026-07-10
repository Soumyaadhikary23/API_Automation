package com.rebelfoods.eatsure.asserts.mami;

import com.rebelfoods.eatsure.asserts.VerifyResponse;
import io.qameta.allure.Step;
import io.restassured.response.Response;

public class VerifyGetMasterConfigResponse extends VerifyResponse<VerifyGetMasterConfigResponse> {
    public VerifyGetMasterConfigResponse(Response response) {

        super(VerifyGetMasterConfigResponse.class, response);
    }

    public static VerifyGetMasterConfigResponse assertThat(Response response) {
        return new VerifyGetMasterConfigResponse(response);
    }

    @Step("Validate code is: {expectedCode}")
    public VerifyGetMasterConfigResponse validateCode(Integer expectedCode) {
        Integer actualCode = response.jsonPath().getInt("code");
        softAssertions.assertThat(actualCode)
                .describedAs("code")
                .isEqualTo(expectedCode);
        return selfType;
    }

    @Step("Validate customer status")
    public VerifyGetMasterConfigResponse validateStatus() {

        String status = response.jsonPath().getString("status");

        softAssertions.assertThat(status)
                .describedAs("Customer Status")
                .isEqualTo("approved");

        return selfType;
    }

    @Step("Validate error message")
    public VerifyGetMasterConfigResponse validateErrorMessage(String expectedMessage) {

        String actualMessage = response.jsonPath().getString("Message");
        if (actualMessage == null) {
            actualMessage = response.jsonPath().getString("message");
        }

        softAssertions.assertThat(actualMessage)
                .describedAs("Error Message")
                .isEqualTo(expectedMessage);

        return selfType;
    }
}
