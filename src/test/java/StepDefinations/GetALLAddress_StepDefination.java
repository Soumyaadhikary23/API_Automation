package StepDefinations;

import Resources.Enum;
import Resources.TokenManager;
import Resources.Utils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.io.IOException;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class GetALLAddress_StepDefination extends Utils {

    public static RequestSpecification request;
    public static Response response;
        @Given("the user has a valid {string} token")
        public void theUserHasAValidToken(String arg0) throws Exception {
            // Write code here that turns the phrase above into concrete actions
            String token = TokenManager.getToken();
            request = given().log().all().spec(requestSpecification())
                    .header("darthvader", token)  // Token as header (CRITICAL!)
                    .header("Client-Source", "13")
                    .header("Brand-Id", "134")
                    .header("App-Version", getGlobalValue("appversion"))
                    .header("device_id", getGlobalValue("deviceid"))
                    .queryParam("darthvader", token)  // Token as query param
                    .queryParam("brand_id", "134")
                    .queryParam("Brand-Id", "134")
                    .queryParam("Client-Os", getGlobalValue("clientOS"))
                    .queryParam("client_source", "13")
                    .queryParam("platform", getGlobalValue("clientOS"))
                    .queryParam("version_code", getGlobalValue("appversion"));

        }

        @When("the user calls api {string} API with {string} request")
        public void theUserCallsApiAPIWithRequest(String resource, String method) {
            Resources.Enum resourceApi= Enum.valueOf(resource);

            if(method.equalsIgnoreCase("POST"))
                response= request.when().post(resourceApi.getResource());
            else if(method.equalsIgnoreCase("GET")){
                response= request.when().get(resourceApi.getResource());
            }

        }

        @Then("the API call is successful with status code {int}")
        public void theAPICallIsSuccessfulWithStatusCode(int statusCode) {
            assertEquals(response.getStatusCode(), statusCode);
        }

        @And("the response contains a list of saved addresses")
        public void theResponseContainsAListOfSavedAddresses() {
            // Write code here that turns the phrase above into concrete actions
            // The API returns "location" key, not "addresses"
            String locations = getJsonPath(response, "location");
            assertEquals(locations != null && !locations.isEmpty(), true);
        }

        @Given("the user has an invalid {string} token")
        public void theUserHasAnInvalidToken(String arg0) throws Exception {
            String invalidToken = TokenManager.getToken() + "ertt";
            request = given().spec(requestSpecification())
                    .header("darthvader", invalidToken)
                    .header("Client-Source", "13")
                    .header("Brand-Id", "134")
                    .queryParam("darthvader", invalidToken)
                    .queryParam("brand_id", "134");

        }

        @Given("the user does not provide a {string} token")
        public void theUserDoesNotProvideAToken(String arg0) throws Exception {
            request = given().spec(requestSpecification())
                    .header("Client-Source", "13")
                    .header("Brand-Id", "134")
                    .queryParam("brand_id", "134");
                    // No darthvader token provided - this is the test scenario

        }

        @Given("the user provides an invalid client_os {string}")
        public void theUserProvidesAnInvalid(String arg0) throws Exception {
            String token = TokenManager.getToken();
            // Don't use requestSpecification() to avoid duplicate client_os
            request = given().log().all()
                    .baseUri(getGlobalValue("baseURL"))
                    .header("Content-Type", "application/json")
                    .header("Client-Os", "eatsure_android")
                    .header("darthvader", token)
                    .header("Client-Source", "13")
                    .header("Brand-Id", "134")
                    .queryParam("app_version", getGlobalValue("appversion"))
                    .queryParam("device_id", getGlobalValue("deviceid"))
                    .queryParam("client_os", "eatsure")  // Invalid client_os
                    .queryParam("darthvader", token)
                    .queryParam("brand_id", "134");
        }

        @Then("the API call fails with status code {int}")
        public void theAPICallFailsWithStatusCode(int statusCode) {
            assertEquals(response.getStatusCode(), statusCode);
        }

        @And("the response contains error {string} {string}")
        public void theResponseContainsError(String key, String expectedValue) {
            assertEquals(getJsonPath(response, key), expectedValue);
        }
    }


