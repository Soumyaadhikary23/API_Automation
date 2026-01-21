package com.rebelfoods.eatsure.stepDefinition;

import static org.testng.Assert.assertEquals;

import com.rebelfoods.eatsure.utils.Utils;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * Common step definitions shared across multiple feature files
 */
public class CommonStepDefinitions extends Utils {

    // Using the static request and response from step definition classes
    // to maintain state across step definition classes
    private RequestSpecification getRequest() {
        // Priority: GetCustomerAllDetails first, then GetALLAddress
        // This ensures the most recently set request is used
        RequestSpecification request = null;

        if (GetCustomerAllDetailsStepDefinitions.request != null) {
            request = GetCustomerAllDetailsStepDefinitions.request;
        } else if (GetAllAddressStepDefinitions.request != null) {
            request = GetAllAddressStepDefinitions.request;
        }

        if (request == null) {
            throw new IllegalStateException("No request specification found. Ensure a Given step has been executed.");
        }

        return request;
    }

    private Response getResponse() {
        // Priority: GetCustomerAllDetails first, then GetALLAddress
        Response response = null;

        if (GetCustomerAllDetailsStepDefinitions.response != null) {
            response = GetCustomerAllDetailsStepDefinitions.response;
        } else if (GetAllAddressStepDefinitions.response != null) {
            response = GetAllAddressStepDefinitions.response;
        }

        if (response == null) {
            throw new IllegalStateException("No response found. Ensure a When step has been executed.");
        }

        return response;
    }

    private void setResponse(Response response) {
        // Set response in both classes to ensure it's available
        GetAllAddressStepDefinitions.response = response;
        GetCustomerAllDetailsStepDefinitions.response = response;
    }

    @When("the user calls api {string} API with {string} request")
    public void theUserCallsApiAPIWithRequest(String resource, String method) {
        com.rebelfoods.eatsure.utils.ApiEndpoint resourceApi = com.rebelfoods.eatsure.utils.ApiEndpoint.valueOf(resource);
        RequestSpecification request = getRequest();

        Response response;
        if (method.equalsIgnoreCase("POST")) {
            response = request.when().post(resourceApi.getResource());
        } else if (method.equalsIgnoreCase("GET")) {
            response = request.when().get(resourceApi.getResource());
        } else {
            throw new IllegalArgumentException("Unsupported HTTP method: " + method);
        }

        setResponse(response);
    }

    @Then("the API call is successful with status code {int}")
    public void theAPICallIsSuccessfulWithStatusCode(int statusCode) {
        assertEquals(getResponse().getStatusCode(), statusCode);
    }

    @Then("the API call fails with status code {int}")
    public void theAPICallFailsWithStatusCode(int statusCode) {
        assertEquals(getResponse().getStatusCode(), statusCode);
    }

    @And("the response contains error {string} {string}")
    public void theResponseContainsError(String key, String expectedValue) {
        assertEquals(getJsonPath(getResponse(), key), expectedValue);
    }
}
