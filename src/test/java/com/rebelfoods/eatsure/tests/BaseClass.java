package com.rebelfoods.eatsure.tests;

import org.testng.annotations.BeforeClass;

import com.rebelfoods.eatsure.api.customer.GenerateOtpAPI;
import com.rebelfoods.eatsure.api.customer.VerifyOtpAPI;
import com.rebelfoods.eatsure.auth.TokenManager;
import com.rebelfoods.eatsure.pojo.request.customer.GenerateOtpRequest;
import com.rebelfoods.eatsure.pojo.request.customer.VerifyOtpRequest;

import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class BaseClass {

    public static String androidToken;
    public static String iosToken;

    @BeforeClass
    public static void setupTokens() {
       
        // Step 1 - Generate OTP

        GenerateOtpRequest generateOtpRequest = new GenerateOtpRequest();
        generateOtpRequest.setPhoneNumber("7220022001");
        generateOtpRequest.setCountryCode("IND");
        generateOtpRequest.setDialingCode("91");
        generateOtpRequest.setIsNewCustomer(false);
        generateOtpRequest.setCommunicationChannel("sms");

        GenerateOtpAPI.generateOtp("10392", "8b141cce36f62e8e", "eatsure_android", generateOtpRequest);

         // Step 2 - Verify OTP

        VerifyOtpRequest verifyOtpRequest = new VerifyOtpRequest();
        verifyOtpRequest.setDeviceId("8b141cce36f62e8e");
        verifyOtpRequest.setPhoneNumber("7220022001");
        verifyOtpRequest.setOtp("1907");
        verifyOtpRequest.setDialingCode("91");
        verifyOtpRequest.setWhatsappOptIn(1);
        verifyOtpRequest.setBrandId(134);
        verifyOtpRequest.setClientSource(13);
        verifyOtpRequest.setConsentSource("App");
        verifyOtpRequest.setSendPlotlineEvents("1");

        Response verifyOtpResponse = VerifyOtpAPI.verifyOtp("10392", "8b141cce36f62e8e",
                "eatsure_android", "13", verifyOtpRequest);

        androidToken = verifyOtpResponse.jsonPath().getString("data.customer.access_token");
    }

    @BeforeClass
     public static void getDarthVaderTokenIos() {
       
        // Step 1 - Generate OTP

        GenerateOtpRequest generateOtpRequest = new GenerateOtpRequest();
        generateOtpRequest.setPhoneNumber("7220022001");
        generateOtpRequest.setCountryCode("IND");
        generateOtpRequest.setDialingCode("91");
        generateOtpRequest.setIsNewCustomer(false);
        generateOtpRequest.setCommunicationChannel("sms");

        GenerateOtpAPI.generateOtp("10392", "8b141cce36f62e8e", "eatsure_ios", generateOtpRequest);

         // Step 2 - Verify OTP

        VerifyOtpRequest verifyOtpRequest = new VerifyOtpRequest();
        verifyOtpRequest.setDeviceId("8b141cce36f62e8e");
        verifyOtpRequest.setPhoneNumber("7220022001");
        verifyOtpRequest.setOtp("1907");
        verifyOtpRequest.setDialingCode("91");
        verifyOtpRequest.setWhatsappOptIn(1);
        verifyOtpRequest.setBrandId(134);
        verifyOtpRequest.setClientSource(13);
        verifyOtpRequest.setConsentSource("App");
        verifyOtpRequest.setSendPlotlineEvents("1");

        Response verifyOtpResponse = VerifyOtpAPI.verifyOtp("10392", "8b141cce36f62e8e",
                "eatsure_ios", "13", verifyOtpRequest);

        iosToken = verifyOtpResponse.jsonPath().getString("data.customer.access_token");

        // Step 3

        TokenManager.setAndroidToken(androidToken);
        TokenManager.setIosToken(androidToken);
    }
}
