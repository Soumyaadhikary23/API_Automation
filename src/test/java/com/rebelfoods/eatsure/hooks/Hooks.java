package com.rebelfoods.eatsure.hooks;

import com.rebelfoods.eatsure.stepDefinition.GetAllAddressStepDefinitions;
import com.rebelfoods.eatsure.stepDefinition.GetCustomerAllDetailsStepDefinitions;
import com.rebelfoods.eatsure.stepDefinition.LoginWithOtpStepDefinitions;
import com.rebelfoods.eatsure.utils.TokenManager;
import com.rebelfoods.eatsure.utils.Utils;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;

public class Hooks {

    @BeforeAll
    public static void beforeAll() {
        RestAssured.filters(new AllureRestAssured());
    }

    @Before(order = 0)
    public void ensureTokenGenerated() throws Exception {
        String token = TokenManager.getToken();
        System.out.println("Token available before scenario: " + token);
    }

    @After(order = 0)
    public void cleanupAfterScenario() {
        // Clear request and response objects to avoid state leakage between scenarios
        GetAllAddressStepDefinitions.request = null;
        GetAllAddressStepDefinitions.response = null;
        GetCustomerAllDetailsStepDefinitions.request = null;
        GetCustomerAllDetailsStepDefinitions.response = null;
        System.out.println("Cleaned up request/response objects after scenario");
    }

    // Run only before scenarios tagged with @VerifyOTP_Negative
    @Before("@VerifyOTP_Negative")
    public void beforeNegativeOTP() throws Exception {
        LoginWithOtpStepDefinitions ls = new LoginWithOtpStepDefinitions();
        ls.generateOTPPayloadWith(Utils.getGlobalValue("mobile_number"), "sms");
        ls.userCallSAPIWithHttpRequest("GenerateOTPAPI", "POST");

    }

}
