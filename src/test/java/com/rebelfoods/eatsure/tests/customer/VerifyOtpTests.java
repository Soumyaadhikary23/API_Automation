package com.rebelfoods.eatsure.tests.customer;

import org.testng.annotations.Test;

import com.rebelfoods.eatsure.api.customer.GenerateOtpAPI;
import com.rebelfoods.eatsure.api.customer.VerifyOtpAPI;
import com.rebelfoods.eatsure.asserts.customer.VerifyGenerateOtpResponse;
import com.rebelfoods.eatsure.asserts.customer.VerifyVerifyOtpResponse;
import com.rebelfoods.eatsure.builders.customer.VerifyOtpRequestBuilder;
import com.rebelfoods.eatsure.dataproviders.CustomerDataProvider;
import com.rebelfoods.eatsure.pojo.request.customer.GenerateOtpRequest;
import com.rebelfoods.eatsure.pojo.testdata.customer.VerifyOtpTestData;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Feature("Customer - Verify OTP - API tests[/v3/customer/verify_otp.json]")
@Slf4j
@Test(groups = { "RegressionTest", "customerRegression", "verifyOtpRegression" })
public class VerifyOtpTests {

    Response verifyOtpResponse = null;

    @Test(description = "Verify OTP API returns success response with access_token after generating OTP across different platforms", dataProvider = "mustHaveVerifyOtpData", dataProviderClass = CustomerDataProvider.class, groups = {"customerRegression", "Smoke", "verifyOtpTests" })
    @Severity(SeverityLevel.CRITICAL)
    public void testWithValidData(VerifyOtpTestData testData) {
        log.info("=== Must-Have: {} ===", testData.getTestName());

        // Step 1: Generate OTP first (required before verify)
        if (testData.getGenerateOtpFirst() != null && testData.getGenerateOtpFirst()) {
            GenerateOtpRequest generateOtpRequest = new GenerateOtpRequest();
            generateOtpRequest.setPhoneNumber(testData.getPhoneNumber());
            generateOtpRequest.setCountryCode("IND");
            generateOtpRequest.setDialingCode("91");
            generateOtpRequest.setIsNewCustomer(false);
            generateOtpRequest.setCommunicationChannel("sms");

            Response generateOtpResponse = GenerateOtpAPI.generateOtp(
                    testData.getAppVersion(), testData.getDeviceId(),
                    testData.getClientOs(), generateOtpRequest);
            VerifyGenerateOtpResponse.assertThat(generateOtpResponse)
                    .statusCodeIs(200)
                    .hasStatusCode(1)
                    .assertAll();
            log.info("Generate OTP status: {}", generateOtpResponse.getStatusCode());
        }

        // Step 2: Verify OTP
        var request = VerifyOtpRequestBuilder.buildRequest(testData);
        verifyOtpResponse = VerifyOtpAPI.verifyOtp(testData.getAppVersion(), testData.getDeviceId(),
                testData.getClientOs(), testData.getClientSource(), request);

        VerifyVerifyOtpResponse.assertThat(verifyOtpResponse)
                .statusCodeIs(testData.getExpectedStatusCode())
                .responseTimeIsLessThan(5000L)
                .hasValidResponseStructure()
                .matchesSchema("schemas/verify-otp-schema.json")
                .hasMessage(testData.getExpectedMessage())
                .hasStatusCodeValue(testData.getExpectedStatusCodeValue())
                .hasDataMessage(testData.getExpectedOtpVerifiedMessage())
                .hasAccessToken()
                .hasPhoneNumber(testData.getExpectedPhoneNumber())
                .hasCustomerName(testData.getExpectedCustomerName())
                .hasCustomerStatus(testData.getExpectedCustomerStatus())
                .hasCustomerId()
                .hasExpiry()
                .hasLocations()
                .assertAll();

        log.info("Must-Have test '{}' completed successfully", testData.getTestName());
    }

    @Test(description = "Verify OTP API returns error response for invalid otp", dataProvider = "invalidOtpVerifyOtpData", dataProviderClass = CustomerDataProvider.class, groups = {"customerRegression", "Smoke", "verifyOtpTests" })
    @Severity(SeverityLevel.CRITICAL)
    public void testWithInvalidOtp(VerifyOtpTestData testData) {
        log.info("=== Negative Test: {} ===", testData.getTestName());

        // Step 1: Generate OTP first (required before verify)
        if (testData.getGenerateOtpFirst() != null && testData.getGenerateOtpFirst()) {
            GenerateOtpRequest generateOtpRequest = new GenerateOtpRequest();
            generateOtpRequest.setPhoneNumber(testData.getPhoneNumber());
            generateOtpRequest.setCountryCode("IND");
            generateOtpRequest.setDialingCode("91");
            generateOtpRequest.setIsNewCustomer(false);
            generateOtpRequest.setCommunicationChannel("sms");

            Response generateOtpResponse = GenerateOtpAPI.generateOtp(
                    testData.getAppVersion(), testData.getDeviceId(),
                    testData.getClientOs(), generateOtpRequest);
            VerifyGenerateOtpResponse.assertThat(generateOtpResponse)
                    .statusCodeIs(200)
                    .hasStatusCode(1)
                    .assertAll();
            log.info("Generate OTP status: {}", generateOtpResponse.getStatusCode());
        }

        // Step 2: Verify OTP
        var request = VerifyOtpRequestBuilder.buildRequest(testData);
        Response response = VerifyOtpAPI.verifyOtp(testData.getAppVersion(), testData.getDeviceId(),
                testData.getClientOs(), testData.getClientSource(), request);

        VerifyVerifyOtpResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode())
                .responseTimeIsLessThan(5000L)
                .hasMessage(testData.getExpectedMessage())
                .hasStatusCodeValue(testData.getExpectedStatusCodeValue())
                .hasData(testData.getExpectedData())
                .hasBusinessErrorCode(testData.getExpectedBusinessErrorCode())
                .assertAll();

        log.info("Negative test '{}' completed successfully", testData.getTestName());
    }

    @Test(description = "Verify OTP API returns error response for blank phone number", dataProvider = "blankPhoneNumberVerifyOtpData", dataProviderClass = CustomerDataProvider.class, groups = {"customerRegression", "Smoke", "verifyOtpTests" })
    @Severity(SeverityLevel.CRITICAL)
    public void testWithBlankPhoneNumber(VerifyOtpTestData testData) {
        log.info("=== Negative Test: {} ===", testData.getTestName());

        // Step 1: Generate OTP first (required before verify)
        if (testData.getGenerateOtpFirst() != null && testData.getGenerateOtpFirst()) {
            GenerateOtpRequest generateOtpRequest = new GenerateOtpRequest();
            generateOtpRequest.setPhoneNumber(testData.getPhoneNumber());
            generateOtpRequest.setCountryCode("IND");
            generateOtpRequest.setDialingCode("91");
            generateOtpRequest.setIsNewCustomer(false);
            generateOtpRequest.setCommunicationChannel("sms");

            Response generateOtpResponse = GenerateOtpAPI.generateOtp(
                    testData.getAppVersion(), testData.getDeviceId(),
                    testData.getClientOs(), generateOtpRequest);
            VerifyGenerateOtpResponse.assertThat(generateOtpResponse)
                    .statusCodeIs(200)
                    .hasStatusCode(1)
                    .assertAll();
            log.info("Generate OTP status: {}", generateOtpResponse.getStatusCode());
        }

        // Step 2: Verify OTP
        var request = VerifyOtpRequestBuilder.buildRequest(testData);
        Response response = VerifyOtpAPI.verifyOtp(testData.getAppVersion(), testData.getDeviceId(),
                testData.getClientOs(), testData.getClientSource(), request);

        VerifyVerifyOtpResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode())
                .responseTimeIsLessThan(5000L)
                .hasMessage(testData.getExpectedMessage())
                .hasStatus(testData.getExpectedStatus())
                .assertAll();

        log.info("Negative test '{}' completed successfully", testData.getTestName());
    }

    @Test(description = "Verify OTP API returns error response for blank otp", dataProvider = "blankOtpVerifyOtpData", dataProviderClass = CustomerDataProvider.class, groups = {"customerRegression", "Smoke", "verifyOtpTests" })
    @Severity(SeverityLevel.CRITICAL)
    public void testWithBlankOtp(VerifyOtpTestData testData) {
        log.info("=== Negative Test: {} ===", testData.getTestName());

        // Step 1: Generate OTP first (required before verify)
        if (testData.getGenerateOtpFirst() != null && testData.getGenerateOtpFirst()) {
            GenerateOtpRequest generateOtpRequest = new GenerateOtpRequest();
            generateOtpRequest.setPhoneNumber(testData.getPhoneNumber());
            generateOtpRequest.setCountryCode("IND");
            generateOtpRequest.setDialingCode("91");
            generateOtpRequest.setIsNewCustomer(false);
            generateOtpRequest.setCommunicationChannel("sms");

            Response generateOtpResponse = GenerateOtpAPI.generateOtp(
                    testData.getAppVersion(), testData.getDeviceId(),
                    testData.getClientOs(), generateOtpRequest);
            VerifyGenerateOtpResponse.assertThat(generateOtpResponse)
                    .statusCodeIs(200)
                    .hasStatusCode(1)
                    .assertAll();
            log.info("Generate OTP status: {}", generateOtpResponse.getStatusCode());
        }

        // Step 2: Verify OTP
        var request = VerifyOtpRequestBuilder.buildRequest(testData);
        Response response = VerifyOtpAPI.verifyOtp(testData.getAppVersion(), testData.getDeviceId(),
                testData.getClientOs(), testData.getClientSource(), request);

        VerifyVerifyOtpResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode())
                .responseTimeIsLessThan(5000L)
                .hasMessage(testData.getExpectedMessage())
                .hasStatus(testData.getExpectedStatus())
                .assertAll();

        log.info("Negative test '{}' completed successfully", testData.getTestName());
    }

}
