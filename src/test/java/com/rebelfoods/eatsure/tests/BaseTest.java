package com.rebelfoods.eatsure.tests;

import org.testng.annotations.BeforeSuite;

import com.rebelfoods.eatsure.api.customer.GenerateOtpAPI;
import com.rebelfoods.eatsure.api.customer.VerifyOtpAPI;
import com.rebelfoods.eatsure.auth.TokenManager;
import com.rebelfoods.eatsure.pojo.request.customer.GenerateOtpRequest;
import com.rebelfoods.eatsure.pojo.request.customer.VerifyOtpRequest;

import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class BaseTest {

    public static String androidToken;
    public static String iosToken;

    @BeforeSuite
    public void setupTokens() {

         System.out.println("BEFORE CLASS EXECUTED");
       
        //Android Token
        // Step 1 - Generate OTP

        GenerateOtpRequest generateOtpRequestAndroid = new GenerateOtpRequest();
        generateOtpRequestAndroid.setPhoneNumber("7220022001");
        generateOtpRequestAndroid.setCountryCode("IND");
        generateOtpRequestAndroid.setDialingCode("91");
        generateOtpRequestAndroid.setIsNewCustomer(false);
        generateOtpRequestAndroid.setCommunicationChannel("sms");

        GenerateOtpAPI.generateOtp("10392", "8b141cce36f62e8e", "eatsure_android", generateOtpRequestAndroid);

         // Step 2 - Verify OTP

        VerifyOtpRequest verifyOtpRequestAndroid = new VerifyOtpRequest();
        verifyOtpRequestAndroid.setDeviceId("8b141cce36f62e8e");
        verifyOtpRequestAndroid.setPhoneNumber("7220022001");
        verifyOtpRequestAndroid.setOtp("1907");
        verifyOtpRequestAndroid.setDialingCode("91");
        verifyOtpRequestAndroid.setWhatsappOptIn(1);
        verifyOtpRequestAndroid.setBrandId(134);
        verifyOtpRequestAndroid.setClientSource(13);
        verifyOtpRequestAndroid.setConsentSource("App");
        verifyOtpRequestAndroid.setSendPlotlineEvents("1");

        Response verifyOtpResponseAndroid = VerifyOtpAPI.verifyOtp("10392", "8b141cce36f62e8e",
                "eatsure_android", "13", verifyOtpRequestAndroid);

        androidToken = verifyOtpResponseAndroid.jsonPath().getString("data.customer.access_token");

        //IOS Token

         // Step 1 - Generate OTP

        GenerateOtpRequest generateOtpRequestIos = new GenerateOtpRequest();
        generateOtpRequestIos.setPhoneNumber("7220022001");
        generateOtpRequestIos.setCountryCode("IND");
        generateOtpRequestIos.setDialingCode("91");
        generateOtpRequestIos.setIsNewCustomer(false);
        generateOtpRequestIos.setCommunicationChannel("sms");

        GenerateOtpAPI.generateOtp("10392", "8b141cce36f62e8e", "eatsure_ios", generateOtpRequestIos);

         // Step 2 - Verify OTP

        VerifyOtpRequest verifyOtpRequestIos = new VerifyOtpRequest();
        verifyOtpRequestIos.setDeviceId("8b141cce36f62e8e");
        verifyOtpRequestIos.setPhoneNumber("7220022001");
        verifyOtpRequestIos.setOtp("1907");
        verifyOtpRequestIos.setDialingCode("91");
        verifyOtpRequestIos.setWhatsappOptIn(1);
        verifyOtpRequestIos.setBrandId(134);
        verifyOtpRequestIos.setClientSource(13);
        verifyOtpRequestIos.setConsentSource("App");
        verifyOtpRequestIos.setSendPlotlineEvents("1");

        Response verifyOtpResponseIos = VerifyOtpAPI.verifyOtp("10392", "8b141cce36f62e8e",
                "eatsure_ios", "13", verifyOtpRequestIos);

        iosToken = verifyOtpResponseIos.jsonPath().getString("data.customer.access_token");

        TokenManager.setAndroidToken(androidToken);
        TokenManager.setIosToken(iosToken);
    }
}