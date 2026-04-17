package com.rebelfoods.eatsure.auth;

import com.rebelfoods.eatsure.api.customer.GenerateOtpAPI;
import com.rebelfoods.eatsure.api.customer.VerifyOtpAPI;
import com.rebelfoods.eatsure.pojo.request.customer.GenerateOtpRequest;
import com.rebelfoods.eatsure.pojo.request.customer.VerifyOtpRequest;

import io.restassured.response.Response;

public class GetDarthVaderToken {

    /**
     * Fetches the access token for Darth Vader.
     *
     * @param clientOs the client operating system
     */
    public static String getToken(String clientOs) {

        // Step 1 - Generate OTP

        GenerateOtpRequest generateOtpRequest = new GenerateOtpRequest();
        generateOtpRequest.setPhoneNumber("7220022001");
        generateOtpRequest.setCountryCode("IND");
        generateOtpRequest.setDialingCode("91");
        generateOtpRequest.setIsNewCustomer(false);
        generateOtpRequest.setCommunicationChannel("sms");

        GenerateOtpAPI.generateOtp("10392", "8b141cce36f62e8e", clientOs, generateOtpRequest);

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
                clientOs, "13", verifyOtpRequest);

        String darthVaderToken = verifyOtpResponse.jsonPath().getString("data.customer.access_token");
        return darthVaderToken;
    }
}
