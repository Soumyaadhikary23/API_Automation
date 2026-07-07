package com.rebelfoods.eatsure.asserts.customer;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.List;
import java.util.Map;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class VerifyGetCustomerAllDetails extends VerifyResponse<VerifyGetCustomerAllDetails> {

    public VerifyGetCustomerAllDetails(Response response) {

        super(VerifyGetCustomerAllDetails.class, response);
    }

    public static VerifyGetCustomerAllDetails assertThat(Response response) {
        return new VerifyGetCustomerAllDetails(response);
    }



    @Step("Validate response schema")
    public VerifyGetCustomerAllDetails validateSchema() {
        softAssertions.assertThat(response.then().body(matchesJsonSchemaInClasspath("schemas/customer-all-details.json")))
                .describedAs("Schema validation")
                .isNotNull();
        return selfType;
    }
     @Step("Validate code is: {expectedCode}")
    public VerifyGetCustomerAllDetails validateCode(Integer expectedCode) {
        Integer actualCode = response.jsonPath().getInt("code");
        softAssertions.assertThat(actualCode)
                .describedAs("code")
                .isEqualTo(expectedCode);
        return selfType;
    }

    @Step("Validate customer id")
    public VerifyGetCustomerAllDetails validateCustomerId() {

        Integer customerId = response.jsonPath().getInt("customer_id");

        softAssertions.assertThat(customerId)
                .describedAs("Customer Id")
                .isNotNull()
                .isGreaterThan(0);

        return selfType;
    }
    @Step("Validate phone number")
    public VerifyGetCustomerAllDetails validatePhoneNumber() {

        String phoneNumber = response.jsonPath().getString("phone_number");

        softAssertions.assertThat(phoneNumber)
                .describedAs("Phone Number")
                .isNotBlank()
                .matches("\\d{10}");

        return selfType;
    }

    @Step("Validate customer name")
    public VerifyGetCustomerAllDetails validateCustomerName() {

        String name = response.jsonPath().getString("name");

        softAssertions.assertThat(name)
                .describedAs("Customer Name")
                .isNotBlank();

        return selfType;
    }

    @Step("Validate customer status")
    public VerifyGetCustomerAllDetails validateStatus() {

        String status = response.jsonPath().getString("status");

        softAssertions.assertThat(status)
                .describedAs("Customer Status")
                .isEqualTo("approved");

        return selfType;
    }

    @Step("Validate access token")
    public VerifyGetCustomerAllDetails validateAccessToken() {

        String accessToken = response.jsonPath().getString("access_token");

        softAssertions.assertThat(accessToken)
                .describedAs("Access Token")
                .isNotBlank();

        return selfType;
    }

    @Step("Validate wallet balance")
    public VerifyGetCustomerAllDetails validateWalletBalance() {

        Integer balance = response.jsonPath().getInt("wallet.balance");

        softAssertions.assertThat(balance)
                .describedAs("Wallet Balance")
                .isGreaterThanOrEqualTo(0);

        return selfType;
    }

    @Step("Validate customer location")
    public VerifyGetCustomerAllDetails validateLocation() {

        List<Map<String, Object>> locations =
                response.jsonPath().getList("location");

        softAssertions.assertThat(locations)
                .describedAs("Location List")
                .isNotNull()
                .isNotEmpty();

        return selfType;
    }

    @Step("Validate first location details")
    public VerifyGetCustomerAllDetails validateFirstLocation() {

        softAssertions.assertThat(
                        response.jsonPath().getString("location[0].city_name"))
                .isNotBlank();

        softAssertions.assertThat(
                        response.jsonPath().getString("location[0].country_code"))
                .isEqualTo("IND");

        softAssertions.assertThat(
                        response.jsonPath().getString("location[0].latitude"))
                .isNotBlank();

        softAssertions.assertThat(
                        response.jsonPath().getString("location[0].longitude"))
                .isNotBlank();

        return selfType;
    }

    @Step("Validate Error Message")
    public VerifyGetCustomerAllDetails validateErrorMessage(String expectedMessage) {

        String actualMessage =
                response.jsonPath().getString("message");

        softAssertions.assertThat(actualMessage)
                .describedAs("Error Message")
                .isEqualTo(expectedMessage);

        return selfType;
    }


}
