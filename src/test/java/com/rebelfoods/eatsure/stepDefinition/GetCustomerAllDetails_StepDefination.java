package com.rebelfoods.eatsure.stepDefinition;

import com.rebelfoods.eatsure.utils.TokenManager;
import com.rebelfoods.eatsure.utils.Utils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.*;

public class GetCustomerAllDetails_StepDefination extends Utils {

    public static RequestSpecification request;
    public static Response response;

    @Given("the user has a valid {string} token for customer details")
    public void theUserHasAValidTokenForCustomerDetails(String arg0) throws Exception {
        // Use the new customerRequestSpecification with all common parameters
        String token = TokenManager.getToken();
        request = given().log().all().spec(customerRequestSpecification(token))
                // Add API-specific headers
                .header("latitude", "19.01352")
                .header("longitude", "73.030255")
                // Add API-specific query parameters
                .queryParam("gcm_id", "fRJ4W7_YRwq4P_8lPFhR0K:APA91bHrjyuG9EB2ahaixv-6Mn0k4n0BssjdQTHZ0zrf9KuALer2UlT1geu1rpUOHewMcMjdyVHRgSMIUAXPvo3it5CKpsBhn-tRmiTh9-vj9XaXbPSok5c")
                .queryParam("check_force_update", "0")
                .queryParam("send_plotline_events", "1")
                .queryParam("order_count_not_required", "true");
    }

    // Common steps moved to CommonStepDefinitions.java to avoid duplication

    @And("the response contains customer details with {string}")
    public void theResponseContainsCustomerDetailsWith(String key) {
        String value = getJsonPath(response, key);
        assertNotNull(value, "Customer " + key + " should not be null");
        assertFalse(value.isEmpty(), "Customer " + key + " should not be empty");
    }

    @And("the response contains customer {string}")
    public void theResponseContainsCustomer(String key) {
        String value = getJsonPath(response, key);
        assertNotNull(value, "Customer " + key + " should not be null");
        assertFalse(value.isEmpty(), "Customer " + key + " should not be empty");
    }

    @And("the response contains customer {string} array")
    public void theResponseContainsCustomerArray(String key) {
        String locations = getJsonPath(response, key);
        assertNotNull(locations, "Customer " + key + " array should not be null");
        
        // Verify it's an array by checking if it starts with '['
        assertTrue(locations.startsWith("[") || response.jsonPath().getList(key) != null,
                   "Response should contain " + key + " array");
        
        // Verify array is not empty
        List<Object> locationList = response.jsonPath().getList(key);
        assertNotNull(locationList, "Location list should not be null");
        assertTrue(locationList.size() > 0, "Location array should contain at least one address");
        
        System.out.println("Total addresses found: " + locationList.size());
    }

    @Given("the user has an invalid {string} token for customer details")
    public void theUserHasAnInvalidTokenForCustomerDetails(String arg0) throws Exception {
        String invalidToken = TokenManager.getToken() + "invalid";
        request = given().log().all().spec(customerRequestSpecification(invalidToken))
                .header("latitude", "19.01352")
                .header("longitude", "73.030255");
    }

    @Given("the user does not provide a {string} token for customer details")
    public void theUserDoesNotProvideATokenForCustomerDetails(String arg0) throws Exception {
        // Use basic requestSpecification without token
        request = given().log().all().spec(requestSpecification())
                .header("Client-Source", "13")
                .header("Brand-Id", "134")
                .header("latitude", "19.01352")
                .header("longitude", "73.030255")
                .queryParam("brand_id", "134");
        // No darthvader token provided - this is the test scenario
    }

    @Given("the user provides an invalid client_os for customer details")
    public void theUserProvidesAnInvalidClientOsForCustomerDetails() throws Exception {
        String token = TokenManager.getToken();
        request = given().log().all()
                .baseUri(getGlobalValue("baseURL"))
                .header("Content-Type", "application/json")
                .header("Client-Os", "invalid_os")
                .header("darthvader", token)
                .header("Client-Source", "13")
                .header("Brand-Id", "134")
                .header("latitude", "19.01352")
                .header("longitude", "73.030255")
                .queryParam("app_version", getGlobalValue("appversion"))
                .queryParam("device_id", getGlobalValue("deviceid"))
                .queryParam("client_os", "invalid_os")
                .queryParam("darthvader", token)
                .queryParam("brand_id", "134");
    }
}
