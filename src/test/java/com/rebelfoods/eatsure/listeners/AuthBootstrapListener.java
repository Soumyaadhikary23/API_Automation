package com.rebelfoods.eatsure.listeners;

import java.io.File;

import org.testng.IExecutionListener;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rebelfoods.eatsure.api.customer.GenerateOtpAPI;
import com.rebelfoods.eatsure.api.customer.VerifyOtpAPI;
import com.rebelfoods.eatsure.auth.AccessTokenContext;
import com.rebelfoods.eatsure.builders.customer.VerifyOtpRequestBuilder;
import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.pojo.request.customer.GenerateOtpRequest;
import com.rebelfoods.eatsure.pojo.testdata.customer.VerifyOtpTestData;
import com.rebelfoods.eatsure.pojo.testdata.customer.VerifyOtpTestDataWrapper;

import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class AuthBootstrapListener implements IExecutionListener {

    @Override
    public void onExecutionStart() {
        if (AccessTokenContext.getAccessToken() != null && !AccessTokenContext.getAccessToken().isBlank()) {
            return;
        }

        synchronized (AuthBootstrapListener.class) {
            if (AccessTokenContext.getAccessToken() != null && !AccessTokenContext.getAccessToken().isBlank()) {
                return;
            }

            VerifyOtpTestData testData = loadBootstrapVerifyOtpData();

            if (testData.getGenerateOtpFirst() != null && testData.getGenerateOtpFirst()) {
                GenerateOtpRequest generateOtpRequest = new GenerateOtpRequest();
                generateOtpRequest.setPhoneNumber(testData.getPhoneNumber());
                generateOtpRequest.setCountryCode("IND");
                generateOtpRequest.setDialingCode(testData.getDialingCode() != null ? testData.getDialingCode().trim() : "91");
                generateOtpRequest.setIsNewCustomer(false);
                generateOtpRequest.setCommunicationChannel("sms");

                GenerateOtpAPI.generateOtp(testData.getAppVersion(), testData.getDeviceId(), testData.getClientOs(),
                        generateOtpRequest);
            }

            var request = VerifyOtpRequestBuilder.buildRequest(testData);
            Response response = VerifyOtpAPI.verifyOtp(testData.getAppVersion(), testData.getDeviceId(),
                    testData.getClientOs(), testData.getClientSource(), request);

            String token = response.jsonPath().getString("data.customer.access_token");
            if (token == null || token.isBlank()) {
                throw new IllegalStateException("Verify OTP bootstrap did not return access token at path data.customer.access_token");
            }

            AccessTokenContext.setAccessToken(token);
            log.info("Bootstrap token set successfully");
        }
    }

    @Override
    public void onExecutionFinish() {
    }

    private static VerifyOtpTestData loadBootstrapVerifyOtpData() {
        String environment = ConfigFactory.getConfig().environment();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-data/" + environment + "/verifyOtpTestData.json";

        ObjectMapper mapper = new ObjectMapper();
        try {
            VerifyOtpTestDataWrapper wrapper = mapper.readValue(new File(filePath), VerifyOtpTestDataWrapper.class);
            if (wrapper == null || wrapper.getTestData() == null || wrapper.getTestData().isEmpty()) {
                throw new IllegalStateException("No verify OTP bootstrap test data found in " + filePath);
            }
            return wrapper.getTestData().get(0);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load verify OTP bootstrap test data from: " + filePath, e);
        }
    }
}
