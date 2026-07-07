package com.rebelfoods.eatsure.asserts.mami;

import com.rebelfoods.eatsure.asserts.VerifyResponse;
import com.rebelfoods.eatsure.asserts.customer.VerifyGetCustomerAllDetails;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class VerifyMasterConfigResponse extends VerifyResponse<VerifyMasterConfigResponse> {
    public VerifyMasterConfigResponse(Response response) {

        super(VerifyMasterConfigResponse.class, response);
    }

    public static VerifyMasterConfigResponse assertThat(Response response) {
        return new VerifyMasterConfigResponse(response);
    }

    @Step("Validate response schema")
    public VerifyMasterConfigResponse validateSchema() {
        softAssertions.assertThat(response.then().body(matchesJsonSchemaInClasspath("schemas/get-master-config-schema.json")))
                .describedAs("Schema validation")
                .isNotNull();
        return selfType;
    }

    @Step("Validate code is: {expectedCode}")
    public VerifyMasterConfigResponse validateCode(Integer expectedCode) {
        Integer actualCode = response.jsonPath().getInt("code");
        softAssertions.assertThat(actualCode)
                .describedAs("code")
                .isEqualTo(expectedCode);
        return selfType;
    }

    @Step("Validate customer status")
    public VerifyMasterConfigResponse validateStatus() {

        String status = response.jsonPath().getString("status");

        softAssertions.assertThat(status)
                .describedAs("Customer Status")
                .isEqualTo("approved");

        return selfType;
    }

    @Step("Validate error message")
    public VerifyMasterConfigResponse validateErrorMessage(String expectedMessage) {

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
