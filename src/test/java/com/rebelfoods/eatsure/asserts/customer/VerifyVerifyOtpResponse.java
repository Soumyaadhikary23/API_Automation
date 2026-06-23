package com.rebelfoods.eatsure.asserts.customer;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class VerifyVerifyOtpResponse extends VerifyResponse<VerifyVerifyOtpResponse> {

    public VerifyVerifyOtpResponse(Response response) {
        super(VerifyVerifyOtpResponse.class, response);
    }

    public static VerifyVerifyOtpResponse assertThat(Response response) {
        return new VerifyVerifyOtpResponse(response);
    }

    @Step("Validate top-level message: {expectedMessage}")
    public VerifyVerifyOtpResponse hasMessage(String expectedMessage) {
        softAssertions.assertThat(response.jsonPath().getString("message"))
                .describedAs("message")
                .isEqualTo(expectedMessage);
        return this;
    }

    @Step("Validate top-level status_code: {expectedStatusCode}")
    public VerifyVerifyOtpResponse hasStatusCodeValue(Integer expectedStatusCode) {
        softAssertions.assertThat(response.jsonPath().getInt("status_code"))
                .describedAs("status_code")
                .isEqualTo(expectedStatusCode);
        return this;
    }

    @Step("Validate data.message: {expectedMessage}")
    public VerifyVerifyOtpResponse hasDataMessage(String expectedMessage) {
        softAssertions.assertThat(response.jsonPath().getString("data.message"))
                .describedAs("data.message")
                .isEqualTo(expectedMessage);
        return this;
    }

    @Step("Validate business_error_code: {expectedBusinessErrorCode}")
    public VerifyVerifyOtpResponse hasBusinessErrorCode(Integer expectedBusinessErrorCode) {
        softAssertions.assertThat(response.jsonPath().getInt("business_error_code"))
                .describedAs("business_error_code")
                .isEqualTo(expectedBusinessErrorCode);
        return this;
    }

    @Step("Validate status: {expectedStatus}")
    public VerifyVerifyOtpResponse hasStatus(String expectedStatus) {
        softAssertions.assertThat(response.jsonPath().getString("status"))
                .describedAs("status")
                .isEqualTo(expectedStatus);
        return this;
    }

    @Step("Validate data: {expectedData}")
    public VerifyVerifyOtpResponse hasData(String expectedData) {
        softAssertions.assertThat(response.jsonPath().getString("data"))
                .describedAs("data")
                .isEqualTo(expectedData);
        return this;
    }

    @Step("Validate data.customer.access_token is present and not empty")
    public VerifyVerifyOtpResponse hasAccessToken() {
        softAssertions.assertThat(response.jsonPath().getString("data.customer.access_token"))
                .describedAs("data.customer.access_token")
                .isNotNull()
                .isNotEmpty();
        return this;
    }

    @Step("Validate data.customer.phone_number: {expectedPhoneNumber}")
    public VerifyVerifyOtpResponse hasPhoneNumber(String expectedPhoneNumber) {
        softAssertions.assertThat(response.jsonPath().getString("data.customer.phone_number"))
                .describedAs("data.customer.phone_number")
                .isEqualTo(expectedPhoneNumber);
        return this;
    }

    @Step("Validate data.customer.name: {expectedName}")
    public VerifyVerifyOtpResponse hasCustomerName(String expectedName) {
        softAssertions.assertThat(response.jsonPath().getString("data.customer.name"))
                .describedAs("data.customer.name")
                .isEqualTo(expectedName);
        return this;
    }

    @Step("Validate data.customer.status: {expectedStatus}")
    public VerifyVerifyOtpResponse hasCustomerStatus(String expectedStatus) {
        softAssertions.assertThat(response.jsonPath().getString("data.customer.status"))
                .describedAs("data.customer.status")
                .isEqualTo(expectedStatus);
        return this;
    }

    @Step("Validate data.customer.customer_id is not null")
    public VerifyVerifyOtpResponse hasCustomerId() {
        softAssertions.assertThat(response.jsonPath().getInt("data.customer.customer_id"))
                .describedAs("data.customer.customer_id")
                .isNotNull()
                .isGreaterThan(0);
        return this;
    }

    @Step("Validate data.customer.expiry is not null")
    public VerifyVerifyOtpResponse hasExpiry() {
        softAssertions.assertThat(response.jsonPath().getLong("data.customer.expiry"))
                .describedAs("data.customer.expiry")
                .isNotNull()
                .isGreaterThan(0L);
        return this;
    }

    @Step("Validate data.customer.location array is present")
    public VerifyVerifyOtpResponse hasLocations() {
        softAssertions.assertThat(response.jsonPath().getList("data.customer.location"))
                .describedAs("data.customer.location")
                .isNotNull()
                .isNotEmpty();
        return this;
    }

    @Step("Validate data.customer.wallet is present")
    public VerifyVerifyOtpResponse hasWallet() {
        softAssertions.assertThat((Object) response.jsonPath().get("data.customer.wallet"))
                .describedAs("data.customer.wallet")
                .isNotNull();
        return this;
    }

    @Step("Validate response structure for successful verify OTP")
    public VerifyVerifyOtpResponse hasValidResponseStructure() {
        softAssertions.assertThat(response.jsonPath().getString("message"))
                .describedAs("message")
                .isNotNull();

        softAssertions.assertThat((Object) response.jsonPath().get("status_code"))
                .describedAs("status_code")
                .isNotNull();

        softAssertions.assertThat(response.jsonPath().getString("data.message"))
                .describedAs("data.message")
                .isNotNull();

        softAssertions.assertThat(response.jsonPath().getMap("data.customer"))
                .describedAs("data.customer")
                .isNotNull();

        return this;
    }

    @Step("Validate error message contains: {expectedErrorMessage}")
    public VerifyVerifyOtpResponse hasErrorMessageContaining(String expectedErrorMessage) {
        softAssertions.assertThat(response.jsonPath().getString("message"))
                .describedAs("error message")
                .contains(expectedErrorMessage);
        return this;
    }

}
