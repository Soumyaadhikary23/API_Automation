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
            request = given().log().all().spec(requestSpecification())
                    .queryParam("darthvader", TokenManager.getToken())
                    .queryParam("brand_id", "134");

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
            assertEquals(!getJsonPath(response, "addresses").isEmpty(), true);
        }

        @Given("the user has an invalid {string} token")
        public void theUserHasAnInvalidToken(String arg0) throws Exception {
            request = given().spec(requestSpecification())
                    .queryParam("darthvader", TokenManager.getToken()+"ertt")
                    .queryParam("brand_id", "134");

        }

        @Given("the user does not provide a {string} token")
        public void theUserDoesNotProvideAToken(String arg0) throws Exception {
            request = given().spec(requestSpecification())
                    .queryParam("brand_id", "134")
                    .queryParam("client_os", getGlobalValue("client_os"));

        }

        @Given("the user provides an invalid client_os {string}")
        public void theUserProvidesAnInvalid(String arg0) throws Exception {
            request = given().spec(requestSpecification())
                    .queryParam("darthvader", TokenManager.getToken())
                    .queryParam("brand_id", "134")
                    .queryParam("client_os", "eatsure");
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


