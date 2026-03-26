package com.rebelfoods.eatsure.asserts.customer;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class VerifyGenerateOtpResponse extends VerifyResponse<VerifyGenerateOtpResponse> {

    public VerifyGenerateOtpResponse(Response response) {
        super(VerifyGenerateOtpResponse.class, response);
    }

    public static VerifyGenerateOtpResponse assertThat(Response response) {
        return new VerifyGenerateOtpResponse(response);
    }

    @Step("Validate message: {expectedMessage}")
    public VerifyGenerateOtpResponse hasMessage(String expectedMessage) {
        softAssertions.assertThat(response.jsonPath().getString("message"))
                .describedAs("message")
                .isEqualTo(expectedMessage);
        return this;
    }

    @Step("Validate status code: {expectedStatusCode}")
    public VerifyGenerateOtpResponse hasStatusCode(Integer expectedStatusCode) {
        softAssertions.assertThat(response.jsonPath().getInt("status_code"))
                .describedAs("status_code")
                .isEqualTo(expectedStatusCode);
        return this;
    }

    @Step("Validate mobile number: {expectedMobileNumber}")
    public VerifyGenerateOtpResponse hasMobileNumber(String expectedMobileNumber) {
        softAssertions.assertThat(response.jsonPath().getString("mobile_number"))
                .describedAs("mobile_number")
                .isEqualTo(expectedMobileNumber);
        return this;
    }

    @Step("Validate SMS limit: {expectedSmsLimit}")
    public VerifyGenerateOtpResponse hasSmsLimit(Integer expectedSmsLimit) {
        softAssertions.assertThat(response.jsonPath().getInt("channel_limits.sms"))
                .describedAs("channel_limits.sms")
                .isEqualTo(expectedSmsLimit);
        return this;
    }

    @Step("Validate WhatsApp limit: {expectedWhatsappLimit}")
    public VerifyGenerateOtpResponse hasWhatsappLimit(Integer expectedWhatsappLimit) {
        softAssertions.assertThat(response.jsonPath().getInt("channel_limits.whatsapp"))
                .describedAs("channel_limits.whatsapp")
                .isEqualTo(expectedWhatsappLimit);
        return this;
    }

    @Step("Validate channel_limits object is not null")
    public VerifyGenerateOtpResponse channelLimitsIsNotNull() {
        softAssertions.assertThat(response.jsonPath().getMap("channel_limits"))
                .describedAs("channel_limits")
                .isNotNull();
        return this;
    }

    @Step("Validate error code: {expectedErrorCode}")
    public VerifyGenerateOtpResponse hasErrorCode(Integer expectedErrorCode) {
        softAssertions.assertThat((Object) response.jsonPath().getInt("error_code"))
                .describedAs("error_code")
                .isEqualTo(expectedErrorCode);
        return this;
    }

    @Step("Validate error message contains: {expectedErrorMessage}")
    public VerifyGenerateOtpResponse hasErrorMessageContaining(String expectedErrorMessage) {
        softAssertions.assertThat(response.jsonPath().getString("message"))
                .describedAs("error message")
                .contains(expectedErrorMessage);
        return this;
    }

    @Step("Validate response structure")
    public VerifyGenerateOtpResponse hasValidResponseStructure() {
        softAssertions.assertThat(response.jsonPath().getString("message"))
                .describedAs("message")
                .isNotNull();

        softAssertions.assertThat(response.jsonPath().getInt("status_code"))
                .describedAs("status_code")
                .isNotNull();

        softAssertions.assertThat(response.jsonPath().getString("mobile_number"))
                .describedAs("mobile_number")
                .isNotNull();

        channelLimitsIsNotNull();

        return this;
    }

}
