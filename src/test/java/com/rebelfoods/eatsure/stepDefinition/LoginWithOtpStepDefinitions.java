package com.rebelfoods.eatsure.stepDefinition;

import com.rebelfoods.eatsure.utils.ApiEndpoint;
import com.rebelfoods.eatsure.utils.TestDataBuild;
import com.rebelfoods.eatsure.utils.Utils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.io.IOException;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class LoginWithOtpStepDefinitions extends Utils {

    public static RequestSpecification request;
    public static Response response;
    static String otp;
    public static String token;


    TestDataBuild data=new TestDataBuild();
    @Given("Generate OTP payload with {string} {string}")
    public void generateOTPPayloadWith(String number, String channel) throws IOException {
        // Always read the phone number from Global.properties, ignore the incoming placeholder
        String phoneNumber = getGlobalValue("mobile_number");
        request = given()
                .spec(requestSpecification())
                .body(data.GenerateOTPPayload(phoneNumber, channel));
    }

    @When("user call's {string} API with {string} http request")
    public void userCallSAPIWithHttpRequest(String resource, String method) {
        ApiEndpoint resourceApi = ApiEndpoint.valueOf(resource);

        if(method.equalsIgnoreCase("POST"))
            response= request.when().post(resourceApi.getResource());
        else if(method.equalsIgnoreCase("GET")){
            response= request.when().get(resourceApi.getResource());
        }
    }

    @Then("the api call is success with status code {int}")
    public void theApiCallIsSuccessWithStatusCode(int arg0) {

        assertEquals(response.getStatusCode(),200);
    }
    @And("{string} in response body is {string}")
    public void inResponseBodyIs(String keyValue, String Expectedvalue) {

        assertEquals(getJsonPath(response,keyValue),Expectedvalue);

    }


    @And("Verify the otp from the {string} Api")
    public void verifyTheOtpFromTheApi(String resource) throws IOException {
        // Always read the phone number from Global.properties
        String mobileNum = getGlobalValue("mobile_number");

        request = given().spec(requestSpecification())
                .queryParam("phone_number", mobileNum)
                .queryParam("anakin", "eab8102088f011e894012940773d1c99");
        userCallSAPIWithHttpRequest(resource,"GET");
        otp= getJsonPath(response,"otp");

    }


    @Given("verify otp payload")
    public void verifyOtpPayload() throws IOException {
        request= given().spec(requestSpecification()).body(data.VerifyOTPPayload(otp));

    }

    @And("get the {string}")
    public void getThe(String arg0) {

        token=getJsonPath(response,"customer.access_token");
    }
}
