package com.rebelfoods.eatsure.tests.customer;

import org.testng.annotations.Test;

import com.rebelfoods.eatsure.api.customer.GenerateOtpAPI;
import com.rebelfoods.eatsure.asserts.customer.VerifyGenerateOtpResponse;
import com.rebelfoods.eatsure.dataproviders.CustomerDataProvider;
import com.rebelfoods.eatsure.pojo.request.customer.GenerateOtpRequest;
import com.rebelfoods.eatsure.pojo.testdata.customer.GenerateOtpTestData;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Feature("Customer - Generate OTP - API tests[/v3/customer/generate_otp.json]")
@Slf4j
@Test(groups = {"RegressionTest", "customerRegression", "generateOtpRegression"})
public class GenerateOtpTests {

    @Test(description = "Verify generate OTP returns success response with correct data across platforms",
            dataProvider = "mustHaveGenerateOtpData", dataProviderClass = CustomerDataProvider.class,
            groups = {"customerRegression", "Smoke", "generateOtpTests"})
    @Severity(SeverityLevel.CRITICAL)
    public void testWithValidData(GenerateOtpTestData testData) {
        log.info("=== Must-Have: {} ===", testData.getTestName());

        GenerateOtpRequest request = buildRequest(testData);
        Response response = GenerateOtpAPI.generateOtp(testData.getAppVersion(), testData.getDeviceId(),
                testData.getClientOs(), request);

        VerifyGenerateOtpResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode())
                .responseTimeIsLessThan(5000L)
                .matchesSchema("schemas/generate-otp-schema.json")
                .hasValidResponseStructure()
                .hasMessage(testData.getExpectedMessage())
                .hasStatusCode(testData.getExpectedStatusCodeValue())
                .hasMobileNumber(testData.getExpectedMobileNumber())
                .hasSmsLimit(testData.getExpectedSmsLimit())
                .hasWhatsappLimit(testData.getExpectedWhatsappLimit())
                .channelLimitsIsNotNull()
                .assertAll();

        log.info("Must-Have test '{}' completed successfully", testData.getTestName());
    }

    @Test(description = "Verify generate OTP with different communication channels and customer types",
            dataProvider = "goodToHaveGenerateOtpData", dataProviderClass = CustomerDataProvider.class,
            groups = {"customerRegression", "generateOtpTests"})
    @Severity(SeverityLevel.NORMAL)
    public void testGoodToHaveValidations(GenerateOtpTestData testData) {
        log.info("=== Good-to-Have: {} ===", testData.getTestName());

        GenerateOtpRequest request = buildRequest(testData);
        Response response = GenerateOtpAPI.generateOtp(testData.getAppVersion(), testData.getDeviceId(),
                testData.getClientOs(), request);

        VerifyGenerateOtpResponse assertThat = VerifyGenerateOtpResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode())
                .matchesSchema("schemas/generate-otp-schema.json")
                .hasValidResponseStructure()
                .hasMessage(testData.getExpectedMessage())
                .hasStatusCode(testData.getExpectedStatusCodeValue())
                .hasMobileNumber(testData.getExpectedMobileNumber());

        // Only validate channel limits if expected to exist
        if (testData.getHasChannelLimits() != null && testData.getHasChannelLimits()) {
            assertThat.hasSmsLimit(testData.getExpectedSmsLimit())
                    .hasWhatsappLimit(testData.getExpectedWhatsappLimit())
                    .channelLimitsIsNotNull();
        }

        assertThat.assertAll();

        log.info("Good-to-Have test '{}' completed successfully", testData.getTestName());
    }

    @Test(description = "Verify generate OTP with invalid/edge-case parameters",
            dataProvider = "negativeGenerateOtpData", dataProviderClass = CustomerDataProvider.class,
            groups = {"customerRegression", "generateOtpTests"})
    @Severity(SeverityLevel.NORMAL)
    public void testNegativeScenarios(GenerateOtpTestData testData) {
        log.info("=== Negative: {} ===", testData.getTestName());

        GenerateOtpRequest request = buildRequest(testData);
        Response response = GenerateOtpAPI.generateOtp(testData.getAppVersion(), testData.getDeviceId(),
                testData.getClientOs(), request);

        VerifyGenerateOtpResponse assertThat = VerifyGenerateOtpResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode());

        // For 200 status codes with business logic responses
        if (testData.getExpectedStatusCode() == 200 && testData.getExpectedMessage() != null) {
            assertThat.hasMessage(testData.getExpectedMessage());
            
            // Only validate status_code if it exists in response (not for error responses with "code" field)
            if (response.jsonPath().get("status_code") != null) {
                assertThat.hasStatusCode(testData.getExpectedStatusCodeValue())
                        .hasMobileNumber(testData.getExpectedMobileNumber());
            }
            
            if (testData.getHasChannelLimits() != null && testData.getHasChannelLimits()) {
                assertThat.hasSmsLimit(testData.getExpectedSmsLimit())
                        .hasWhatsappLimit(testData.getExpectedWhatsappLimit())
                        .channelLimitsIsNotNull();
            }
        }

        // For 400 status codes, validate error message if required
        if (testData.getExpectedStatusCode() == 400 && 
            testData.getValidateResponseBody() != null && testData.getValidateResponseBody() &&
            testData.getExpectedErrorMessage() != null) {
            assertThat.hasErrorMessageContaining(testData.getExpectedErrorMessage());
        }

        assertThat.assertAll();

        log.info("Negative test '{}' completed successfully", testData.getTestName());
    }

    private GenerateOtpRequest buildRequest(GenerateOtpTestData testData) {
        GenerateOtpRequest request = new GenerateOtpRequest();
        request.setPhoneNumber(testData.getPhoneNumber());
        request.setCountryCode(testData.getCountryCode());
        request.setDialingCode(testData.getDialingCode());
        request.setIsNewCustomer(testData.getIsNewCustomer());
        request.setCommunicationChannel(testData.getCommunicationChannel());
        return request;
    }

}
