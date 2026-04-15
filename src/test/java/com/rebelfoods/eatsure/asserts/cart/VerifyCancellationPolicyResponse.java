package com.rebelfoods.eatsure.asserts.cart;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

import io.qameta.allure.Step;
import io.restassured.response.Response;

public class VerifyCancellationPolicyResponse extends VerifyResponse<VerifyCancellationPolicyResponse> {

    public VerifyCancellationPolicyResponse(Response response) {
        super(VerifyCancellationPolicyResponse.class, response);
    }

    public static VerifyCancellationPolicyResponse assertThat(Response response) {
        return new VerifyCancellationPolicyResponse(response);
    }

    @Step("Validate code is: {expectedCode}")
    public VerifyCancellationPolicyResponse validateCode(Integer expectedCode) {
        Integer actualCode = response.jsonPath().getInt("code");
        softAssertions.assertThat(actualCode)
                .describedAs("code")
                .isEqualTo(expectedCode);

        return this;
    }

    @Step("Validate message is: {expectedMessage}")
    public VerifyCancellationPolicyResponse validateMessage(String expectedMessage) {
        String actualMessage = response.jsonPath().getString("message");
        softAssertions.assertThat(actualMessage)
                .describedAs("message")
                .isEqualTo(expectedMessage);

        return this;
    }

    @Step("Validate isActive is: {expectedIsActive}")
    public VerifyCancellationPolicyResponse validateIsActive(Integer expectedIsActive) {
        Integer actualIsActive = response.jsonPath().getInt("data.is_active");
        softAssertions.assertThat(actualIsActive)
                .describedAs("data.is_active")
                .isEqualTo(expectedIsActive);

        return this;
    }

    @Step("Validate heading is: {expectedHeading}")
    public VerifyCancellationPolicyResponse validateHeading(String expectedHeading) {
        String actualHeading = response.jsonPath().getString("data.heading");
        softAssertions.assertThat(actualHeading)
                .describedAs("data.heading")
                .isEqualTo(expectedHeading);

        return this;
    }

    @Step("Validate sub-heading is: {expectedSubHeading}")
    public VerifyCancellationPolicyResponse validateSubHeading(String expectedSubHeading) {
        String actualSubHeading = response.jsonPath().getString("data.sub_heading");
        softAssertions.assertThat(actualSubHeading)
                .describedAs("data.sub_heading")
                .isEqualTo(expectedSubHeading);

        return this;
    }

    @Step("Validate footer text is: {expectedFooterText}")
    public VerifyCancellationPolicyResponse validateFooterText(String expectedFooterText) {
        String actualFooterText = response.jsonPath().getString("data.footer_text");
        softAssertions.assertThat(actualFooterText)
                .describedAs("data.footer_text")
                .isEqualTo(expectedFooterText);

        return this;
    }

    @Step("Validate link url is: {expectedLinkUrl}")
    public VerifyCancellationPolicyResponse validateLinkUrl(String expectedLinkUrl) {
        String actualLinkUrl = response.jsonPath().getString("data.link_url");
        softAssertions.assertThat(actualLinkUrl)
                .describedAs("data.link_url")
                .isEqualTo(expectedLinkUrl);

        return this;
    }

    @Step("Validate error code is: {expectedErrorCode}")
    public VerifyCancellationPolicyResponse validateErrorCode(Integer expectedErrorCode) {
        var json = response.jsonPath();
        Integer actualErrorCode;

        if (json.get("errorCode") != null) {
            actualErrorCode = json.getInt("errorCode");
        } else {
            actualErrorCode = json.getInt("error_code");
        }

        softAssertions.assertThat(actualErrorCode)
                .describedAs("error code")
                .isEqualTo(expectedErrorCode);

        return this;
    }

    @Step("Validate status is: {expectedStatus}")
    public VerifyCancellationPolicyResponse validateStatus(String expectedStatus) {
        String actualStatus = response.jsonPath().getString("status");
        softAssertions.assertThat(actualStatus)
                .describedAs("status")
                .isEqualTo(expectedStatus);

        return this;
    }

    @Step("Validate message contains: {expectedMessage}")
    public VerifyCancellationPolicyResponse containsValue(String expectedMessage) {
        String actualMessage = response.jsonPath().getString("message");
        softAssertions.assertThat(actualMessage)
                .describedAs("message")
                .contains(expectedMessage);

        return this;
    }
}
